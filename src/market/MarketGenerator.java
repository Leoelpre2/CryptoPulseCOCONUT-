
package market;

import DAO.CryptoDAO;
import java.util.Random;
import models.Crypto;

public class MarketGenerator implements Runnable{
    private final MarketManager market;
    private final MarketBroadcaster broadcaster;
    private final CryptoDAO cdao;
    private final Random randal;

    public MarketGenerator(MarketManager market, MarketBroadcaster broadcaster) {
        this.market = market;
        this.broadcaster = broadcaster;
        this.cdao = new CryptoDAO();
        this.randal = new Random();
    }

    @Override
    public void run(){
        while(true){
            try{
                
                updatePrice();
                Thread.sleep(2000);
            }catch(InterruptedException e){
                System.out.println("Generador detenido");
                break;
            }catch(Exception e){ 
                System.out.println("ERROR EN MARKET GENERATOR");
                e.printStackTrace();
                break;
            }
        }
    }
    
    private void updatePrice(){
        for(Crypto crypto : market.getAllCrypto()){
            double currentPrice = crypto.getPrecio_actual();
            double factor = 0.95 + randal.nextDouble() * 0.10;
            double newPrice = currentPrice * factor;
            
            market.updatePrice(crypto.getSimbolo(), newPrice);
            
            cdao.updatePrice(crypto.getId(), newPrice);
            
            System.out.println(crypto.getSimbolo() + "->"+ newPrice);
        }
        
        broadcaster.broadcastMarket(market.getAllCrypto());
    }
    public void testUpdatePrice(){
        updatePrice();
    }   
    
    
}
