
package network;
import java.net.Socket;
public class ClientHandler implements Runnable {
    private Socket socket;
    
    public ClientHandler(Socket socket){
        this.socket = socket;
    }
    
    @Override
    public void run(){
        try{
            System.out.println("Cliente conectado: "+ socket.getInetAddress());
        }catch(Exception e){
            System.out.println("Error: ");
            e.printStackTrace();
        }
    }
}
