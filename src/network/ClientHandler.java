
package network;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.net.Socket;

import com.google.gson.Gson;
import market.*;
import shared.*;
import DAO.*;
import java.util.ArrayList;
import models.*;
import services.*;
import orders.*;
import shared.*;
public class ClientHandler implements Runnable {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private Gson gson;
    private MarketManager market;
    private MarketBroadcaster broadcaster;
    private UserDAO userdao;
    private WalletDAO walletdao;
    private TransactionDAO transactiondao;
    private TransactionService transactionService;
    
    public ClientHandler(Socket socket, MarketManager market, MarketBroadcaster broadcaster){
        
        this.socket = socket;
        this.market = market;
        this.broadcaster = broadcaster;
        userdao = new UserDAO();
        walletdao = new WalletDAO();
        transactiondao = new TransactionDAO();
        transactionService = new TransactionService(market);
        gson = new Gson();
                
        try{
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            broadcaster.addClient(out);
        }catch(IOException e){
            System.out.println("Error: ");
            e.printStackTrace();
        }
        
    }
    
    @Override
    public void run(){
        try{
            System.out.println("Cliente conectado: "+ socket.getInetAddress());
            String json;
            while((json = in.readLine()) != null){
            System.out.println("""
                               JSON recibido: 
                               """+json);
            Message msg = gson.fromJson(json,Message.class);
            processMessage(msg);
        }
        }catch(IOException e){
            System.out.println("Cliente desconectado");
            e.printStackTrace();
        }finally{
            broadcaster.removeClient(out);
            try {
                socket.close();
            } catch (IOException e) {
                System.out.println("Error al cerrar socket");
            }
        }
    }
    
    private void processMessage(Message msg){
            
    System.out.println(
            "Tipo recibido: "
            + msg.getType()
    );
        switch(msg.getType()){
            case MARKET:
                sendMarket();
                break;   
            case BUY:
                handBuy(msg);
                break;
            case SELL:
                handSell(msg);
                break;
            case WALLET: 
                handWallet(msg);
                break;
            case HISTORY:
                handHistory(msg);
                break;
            case VOLUME:
                handVolume(msg);
                break;
            case LOGIN:
                handLogin(msg);
                break;
            default:
                sendError("Mensaje no soportado");
                break;
        }
    }
    
    private void sendMarket(){      
        String marketJson = gson.toJson(market.getAllCrypto());          
        Message response = new Message(MessageType.MARKET, marketJson);
        String jsonResponse = gson.toJson(response);
        synchronized (out) {
            out.println(jsonResponse);
            out.flush();
        }
    }
    
    
    private void handLogin(Message msg){
        String nombre = msg.getPayload();
        User user = userdao.findByName(nombre);
        if(user != null){
            System.out.println("Usuario encontrado.");
            sendMessage(MessageType.SUCCESS,gson.toJson(user));
        }else{
             sendMessage(MessageType.ERROR,"No se encontro el usuario");           
        }
    }
    
    private void handBuy(Message msg){
        try{
            OrderRequest request = gson.fromJson(msg.getPayload(),OrderRequest.class);
            BuyOrder order = new BuyOrder(request.getUserId(), request.getCryptoId(),request.getAmount());
            boolean success = transactionService.processOrder(order);

            if(success){
                sendMessage( MessageType.SUCCESS,"Compra realizada" );

            }else{
                sendMessage(MessageType.ERROR,"No fue posible completar la compra");
            }

        }catch(Exception e){
            sendMessage(MessageType.ERROR, e.getMessage());
        }
    }
    
    private void handSell(Message msg){
        try{
            OrderRequest request = gson.fromJson(msg.getPayload(), OrderRequest.class);
            SellOrder order = new SellOrder(request.getUserId(),request.getCryptoId(),request.getAmount());

            boolean success = transactionService.processOrder(order);

            if(success){
                sendMessage(MessageType.SUCCESS,"Venta realizada");
                
            }else{
                sendMessage(MessageType.ERROR,"No fue posible completar la venta");
            }

        }catch(Exception e){
            sendMessage(MessageType.ERROR, e.getMessage());
        }
    }
    
    private void handWallet(Message msg){
        try{
            int userId = Integer.parseInt(msg.getPayload());
            sendMessage(MessageType.WALLET, gson.toJson(walletdao.getWalletByUser(userId)));
        }catch(Exception e){
            sendMessage(MessageType.ERROR, "ID inválido");
        }
    }
    
    private void handHistory(Message msg){
         try{
            int userId = Integer.parseInt(msg.getPayload());
            sendMessage(MessageType.HISTORY,gson.toJson(transactiondao.findByUserId(userId)));
        }catch(Exception e){
            sendMessage(MessageType.ERROR,"ID inválido");
        }
    }
    
    private void handVolume(Message msg){
       sendMessage(MessageType.VOLUME,gson.toJson(transactionService.getVolumeRanking()));
    }
    
    private void sendError(String error){
        Message response = new Message(MessageType.ERROR,error);
        synchronized (out) {
            out.println(gson.toJson(response));
            out.flush();
        }
    }
    
    private void sendMessage( MessageType type, String payload){
        Message response = new Message( type, payload);
        synchronized (out) {
            out.println( gson.toJson(response));
            out.flush();
        }
    }
}
