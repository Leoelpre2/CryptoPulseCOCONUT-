
package cryptopulseserver;
import database.*;
import DAO.*;
import java.sql.Connection;
import models.*;
import market.*;
import services.*;
import orders.*;
import network.*;
public class CryptopulseSERVER {

    public static void main(String[] args) {
        MarketManager market = new MarketManager();
        MarketBroadcaster broadcaster = new MarketBroadcaster();
        market.loadMarket();
        Thread marketThread = new Thread(new MarketGenerator(market, broadcaster));
        marketThread.start();
        UserDAO udao = new UserDAO();
        ServerListener server = new ServerListener(market, broadcaster);
        server.start();
    }
}
        


        

    

