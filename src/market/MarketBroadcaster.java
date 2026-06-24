
package market;

import com.google.gson.Gson;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;
import models.Crypto;
import shared.Message;
import shared.MessageType;

public class MarketBroadcaster {
    private final CopyOnWriteArrayList<PrintWriter> clients;
    private final Gson gson;
    
    public MarketBroadcaster() {
        clients = new CopyOnWriteArrayList<>();
        gson = new Gson();
    }
    
    public void addClient(PrintWriter out) {
        if (out != null) {
            clients.addIfAbsent(out);
        }
    }
    
    public void removeClient(PrintWriter out) {
        clients.remove(out);
    }
    
    public void broadcastMarket(Collection<Crypto> market) {
        Message message = new Message(MessageType.MARKET_UPDATE, gson.toJson(market));
        String json = gson.toJson(message);
        
        for (PrintWriter client : clients) {
            synchronized (client) {
                client.println(json);
                client.flush();
            }
        }
    }
    
}
