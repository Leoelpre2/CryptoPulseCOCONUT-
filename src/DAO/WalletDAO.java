
package DAO;
import models.WalletItem;

import database.*;

import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import java.sql.Connection;
public class WalletDAO extends DatabaseConnection{
    public WalletDAO(){
        super();
    }

    public WalletDAO(Connection connection){
        super(connection);
    }
    
    
    public ArrayList<WalletItem> getWalletByUser(int id){
        try{    
           PreparedStatement ps;
           ResultSet rs;
           ps = getDbpointer().prepareStatement("SELECT c.crypto_id, c.usuario_id, c.cantidad, cr.simbolo"
                   + " FROM cartera c INNER JOIN criptomonedas cr ON c.crypto_id = cr.id WHERE c.usuario_id = ?");
           ps.setInt(1, id);
           rs = ps.executeQuery(); 
           ArrayList<WalletItem> wallet = new ArrayList<>();
           while(rs.next()){
               wallet.add(new WalletItem(rs.getInt("usuario_id"), rs.getInt("crypto_id"), rs.getDouble("cantidad")));   
           }
           rs.close();
           ps.close();  
           return wallet;
            
        }catch(SQLException e){
            System.out.println("Error al encontrar la CARTERA: "+ e.getMessage());
            return null;
        }
    }
    
    public WalletItem findWalletItem(int usuario_id, int crypto_id){
        try{    
           PreparedStatement ps;
           ResultSet rs;
           ps = getDbpointer().prepareStatement("SELECT * FROM cartera WHERE usuario_id = ? AND crypto_id = ?");
           ps.setInt(1, usuario_id);
           ps.setInt(2, crypto_id);
           rs = ps.executeQuery(); 
           WalletItem wallet = null;
           if(rs.next()){
               wallet = new WalletItem();
               wallet.setUsuario_id(rs.getInt("usuario_id"));
               wallet.setCrypto_id(rs.getInt("crypto_id"));
               wallet.setCantidad(rs.getDouble("cantidad"));
           }
           rs.close();
           ps.close();  
           return wallet;
            
        }catch(SQLException e){
            System.out.println("Error al encontrar item: "+ e.getMessage());
            return null;
        }
        
    }
    
    public boolean addCrypto(int usuario_id, int crypto_id, double cantidad){
         try{    
           PreparedStatement ps;     
           ps = getDbpointer().prepareStatement("INSERT INTO cartera(usuario_id, crypto_id,cantidad) VALUES(?,?,?)");
           ps.setInt(1, usuario_id);
           ps.setInt(2, crypto_id);
           ps.setDouble(3, cantidad);
           ps.executeUpdate(); 

           ps.close();          
           return true;
        }catch(SQLException e){
            System.out.println("Error al insertar criptomoneda: "+ e.getMessage());
            return false;
        }       
    }
    
    public boolean updateAmount(int usuario_id, int crypto_id, double cantidad){
        try{    
           PreparedStatement ps;     
           ps = getDbpointer().prepareStatement("UPDATE cartera SET cantidad = ? WHERE usuario_id = ? AND crypto_id = ?");
           ps.setDouble(1, cantidad);
           ps.setInt(2, usuario_id);
           ps.setInt(3, crypto_id);
           
           ps.executeUpdate(); 
           ps.close();          
           return true;
        }catch(SQLException e){
            System.out.println("Error al actualizar criptomoneda dentro de la cartera: "+ e.getMessage());
            return false;
        }
    }
    
    public boolean deleteCrypto(int usuario_id, int crypto_id){
        try{    
           PreparedStatement ps;     
           ps = getDbpointer().prepareStatement("DELETE FROM cartera WHERE usuario_id = ? AND crypto_id = ?");
           ps.setInt(1, usuario_id);
           ps.setInt(2, crypto_id);
           ps.executeUpdate(); 
           ps.close();          
           return true;
        }catch(SQLException e){
            System.out.println("Error al eliminar criptomoneda dentro de la cartera: "+ e.getMessage());
            return false;
        }
    }
    
}
