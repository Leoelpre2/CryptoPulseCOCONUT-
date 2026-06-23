
package services;
import DAO.*;
import java.util.ArrayList;
import market.MarketManager;
import orders.*;
import models.*;
public class TransactionService {
    private UserDAO userDAO;
    private WalletDAO walletDAO;
    private TransactionDAO transactionDAO;
    private CryptoDAO cryptoDAO;
    private MarketManager market;

    public TransactionService(MarketManager market) {
        this.market = market;
        userDAO = new UserDAO();
        walletDAO = new WalletDAO();
        transactionDAO = new TransactionDAO();
        cryptoDAO = new CryptoDAO();
    }
    
    public boolean buy(BuyOrder order){
        User user = userDAO.findById(order.getUserId());
        Crypto crypto = cryptoDAO.findById(order.getCryptoId());
        
        if(user == null || crypto == null){
            return false;
        }
        double total = crypto.getPrecio_actual() * order.getAmount();
        if(user.getSaldo_fiat() < total){
            System.out.println("¡Saldo insuficiente!");
            return false;
        }
        userDAO.updateBalance(user.getId(), user.getSaldo_fiat() - total);
        WalletItem wallet = walletDAO.findWalletItem(user.getId(), crypto.getId());
        if(wallet == null){
            walletDAO.addCrypto(user.getId(), crypto.getId(), order.getAmount());
        }else{
            walletDAO.updateAmount(user.getId(), crypto.getId(), wallet.getCantidad()+order.getAmount());
        }
        Transaction tx = new Transaction();
        tx.setUsuario_id(user.getId());
        tx.setCrypto_id(crypto.getId());
        tx.setTipo("COMPRA");
        tx.setCantidad(order.getAmount());
        tx.setPrecio_unitario(crypto.getPrecio_actual());
        tx.setTotal(total);
        transactionDAO.save(tx);
        return true;
    }
    
    public boolean sell(SellOrder order){
         User user = userDAO.findById(order.getUserId());
         Crypto crypto = cryptoDAO.findById(order.getCryptoId());
         WalletItem wallet = walletDAO.findWalletItem(user.getId(), crypto.getId());
         if(wallet.getCantidad() < order.getAmount()){
             return false;
         }
         if(wallet == null){
             System.out.println("¡Usted no tiene esta criptomoneda!");
             return false;
         }
         if(wallet.getCantidad() < order.getAmount()){
             System.out.println("¡Usted no tiene suficientes criptomonedas!");
         }
         
         double total = order.getAmount() * crypto.getPrecio_actual();
         walletDAO.updateAmount(user.getId(), crypto.getId(), wallet.getCantidad() - order.getAmount());
         userDAO.updateBalance(user.getId(), user.getSaldo_fiat() + total);
         Transaction tx = new Transaction();
         tx.setUsuario_id(user.getId());
         tx.setCrypto_id(crypto.getId());
         tx.setTipo("VENTA");
         tx.setCantidad(order.getAmount());
         tx.setPrecio_unitario(crypto.getPrecio_actual());
         tx.setTotal(total);
             transactionDAO.save(tx);
         
         
         double remaining = wallet.getCantidad() - order.getAmount();
         if(remaining <= 0){
             walletDAO.deleteCrypto(user.getId(), crypto.getId());
         }
         return true; 
    }
    
    public boolean processOrder(Order order){
        if(order instanceof BuyOrder){
            return buy((BuyOrder) order);
        }
        
        if(order instanceof SellOrder){
            return sell((SellOrder) order);
            
        }
        return false;
    }
    
    public ArrayList<VolumeData> getVolumeRanking() {
        return transactionDAO.getTradingVolume();
    }
    
    
}
