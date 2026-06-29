package services;

import DAO.*;
import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import orders.*;
import models.*;

public class TransactionService {
    private static final ConcurrentHashMap<Integer, Object> USER_LOCKS = new ConcurrentHashMap<>();
    
    private TransactionDAO transactionDAO;

    public TransactionService() {
        this.transactionDAO = new TransactionDAO();
    }
    
    public boolean buy(BuyOrder order){
        synchronized (getUserLock(order.getUserId())) {
            try (Connection connection = new DatabaseConnection().getDbpointer()) {
                connection.setAutoCommit(false);
                UserDAO userDAO = new UserDAO(connection);
                WalletDAO walletDAO = new WalletDAO(connection);
                TransactionDAO transactionDAO = new TransactionDAO(connection);
                CryptoDAO cryptoDAO = new CryptoDAO(connection);

                User user = userDAO.findById(order.getUserId());
                Crypto crypto = cryptoDAO.findById(order.getCryptoId());

                if(user == null || crypto == null){
                    connection.rollback();
                    return false;
                }
                
                double total = crypto.getPrecio_actual() * order.getAmount();
                if(order.getAmount() <= 0 || user.getSaldo_fiat() < total){
                    System.out.println("Saldo insuficiente o cantidad inválida");
                    connection.rollback();
                    return false;
                }
                
                boolean balanceUpdated = userDAO.updateBalance(user.getId(), user.getSaldo_fiat() - total);
                if(!balanceUpdated){
                    connection.rollback();
                    return false;
                }

                WalletItem wallet = walletDAO.findWalletItem(user.getId(), crypto.getId());
                boolean walletUpdated;
                if(wallet == null){
                    walletUpdated = walletDAO.addCrypto(user.getId(), crypto.getId(), order.getAmount());
                }else{
                    walletUpdated = walletDAO.updateAmount(user.getId(), crypto.getId(), wallet.getCantidad()+order.getAmount());
                }
                if(!walletUpdated){
                    connection.rollback();
                    return false;
                }
                
                Transaction tx = new Transaction();
                tx.setUsuario_id(user.getId());
                tx.setCrypto_id(crypto.getId());
                tx.setTipo("COMPRA");
                tx.setCantidad(order.getAmount());
                tx.setPrecio_unitario(crypto.getPrecio_actual());
                tx.setTotal(total);
                boolean saved = transactionDAO.save(tx);
                if(!saved){
                    connection.rollback();
                    return false;
                }

                connection.commit();
                return true;
            } catch (Exception e) {
                System.out.println("Error en compra: " + e.getMessage());
                return false;
            }
        }
    }
    
    public boolean sell(SellOrder order){
        synchronized (getUserLock(order.getUserId())) {
            try (Connection connection = new DatabaseConnection().getDbpointer()) {
                connection.setAutoCommit(false);
                UserDAO userDAO = new UserDAO(connection);
                WalletDAO walletDAO = new WalletDAO(connection);
                TransactionDAO transactionDAO = new TransactionDAO(connection);
                CryptoDAO cryptoDAO = new CryptoDAO(connection);

                User user = userDAO.findById(order.getUserId());
                Crypto crypto = cryptoDAO.findById(order.getCryptoId());
                
                if(user == null || crypto == null){
                    connection.rollback();
                    return false;
                }
                
                WalletItem wallet = walletDAO.findWalletItem(user.getId(), crypto.getId());
                if(wallet == null){
                    System.out.println("Usted no tiene esta criptomoneda");
                    connection.rollback();
                    return false;
                }
                if(order.getAmount() <= 0 || wallet.getCantidad() < order.getAmount()){
                    System.out.println("Usted no tiene suficientes criptomonedas o cantidad inválida");
                    connection.rollback();
                    return false;
                }
                
                double total = order.getAmount() * crypto.getPrecio_actual();
                double remaining = wallet.getCantidad() - order.getAmount();
                
                boolean walletUpdated = walletDAO.updateAmount(user.getId(), crypto.getId(), remaining);
                if(!walletUpdated){
                    connection.rollback();
                    return false;
                }

                boolean balanceUpdated = userDAO.updateBalance(user.getId(), user.getSaldo_fiat() + total);
                if(!balanceUpdated){
                    connection.rollback();
                    return false;
                }
                
                Transaction tx = new Transaction();
                tx.setUsuario_id(user.getId());
                tx.setCrypto_id(crypto.getId());
                tx.setTipo("VENTA");
                tx.setCantidad(order.getAmount());
                tx.setPrecio_unitario(crypto.getPrecio_actual());
                tx.setTotal(total);
                boolean saved = transactionDAO.save(tx);
                if(!saved){
                    connection.rollback();
                    return false;
                }
                
                if(remaining <= 0){
                    boolean deleted = walletDAO.deleteCrypto(user.getId(), crypto.getId());
                    if(!deleted){
                        connection.rollback();
                        return false;
                    }
                }

                connection.commit();
                return true;
            } catch (Exception e) {
                System.out.println("Error en venta: " + e.getMessage());
                return false;
            }
        }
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
    
    private Object getUserLock(int userId) {
        return USER_LOCKS.computeIfAbsent(userId, id -> new Object());
    }
}
