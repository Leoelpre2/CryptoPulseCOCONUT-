
package network;

import java.net.ServerSocket;
import java.net.Socket;

public class ServerListener {
    public static final int PORT = 5000;
    public void start(){
        try(ServerSocket server = new ServerSocket(PORT)){
            System.out.println("Servidor iniciando...");
            while(true){
                Socket client = server.accept();
                ClientHandler handler = new ClientHandler(client);
                new Thread(handler).start();
                System.out.println("Cliente conectado");
            }
        }catch(Exception e){
            System.out.println("Error inesperado: ");
            e.printStackTrace();
        }
    }
}
