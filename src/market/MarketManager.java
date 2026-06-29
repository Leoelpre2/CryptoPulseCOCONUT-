
package market;

import DAO.CryptoDAO;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import models.Crypto;

public class MarketManager {
    private ConcurrentHashMap<String, Crypto> market;
    
    public MarketManager(){
        market = new ConcurrentHashMap<>();
    }
    
    public void loadMarket(){
        CryptoDAO cdao = new CryptoDAO();
        for(Crypto crypto: cdao.getAll()){
            market.put(crypto.getSimbolo(), crypto);
        }
        
    }
    
    public ConcurrentHashMap<String, Crypto> getMarket(){ //para obtener todas :v
        return market;
    }
    
    public Crypto getCrypto(String simbolo) { //Buscar una criptomoneda
        return market.get(simbolo);
    }
    
    public Collection<Crypto> getAllCrypto(){
        return market.values();
    }
    
    public void updatePrice(String simbolo, double newPrice){
        Crypto crypto = market.get(simbolo);
        
        if(crypto != null){
            crypto.setPrecio_actual(newPrice);
        }
    }
    
    /*public void printMarket(){ //Metodo de prueba para imprimir lol 
        market.values().forEach(System.out::println);
    }*/
}
