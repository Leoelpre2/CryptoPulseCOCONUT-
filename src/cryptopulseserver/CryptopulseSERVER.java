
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
        market.loadMarket();
        Thread marketThread = new Thread(new MarketGenerator(market));
        marketThread.start();
        
        ServerListener server = new ServerListener(market);
        server.start();
    }
}
        


        

    

