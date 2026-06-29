
package DAO;

import database.*;
import models.Transaction;
import models.VolumeData;

import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;

import java.sql.Connection;
public class TransactionDAO extends DatabaseConnection{
    public TransactionDAO(){
        super();
    }

    public TransactionDAO(Connection connection){
        super(connection);
    }
    
    public boolean save(Transaction tx){
        try{
           PreparedStatement ps;
           ps = getDbpointer().prepareStatement("INSERT INTO transacciones(usuario_id, "
                   + "crypto_id, tipo, cantidad, precio_unitario, total)"
                   + " VALUES(?,?,?,?,?,?)");
           ps.setInt(1, tx.getUsuario_id());
           ps.setInt(2, tx.getCrypto_id());
           ps.setString(3, tx.getTipo());
           ps.setDouble(4, tx.getCantidad());
           ps.setDouble(5, tx.getPrecio_unitario());
           ps.setDouble(6, tx.getTotal());
           ps.executeUpdate();
           ps.close();
           return true;
        }catch(SQLException e){
            System.out.println("Eror al guardar transación: "+e.getMessage());
            return false;
        }
    }
    
    public Transaction findById(int id){
        try{    
           PreparedStatement ps;
           ResultSet rs;
           ps = getDbpointer().prepareStatement("SELECT * FROM transacciones WHERE id = ?");
           ps.setInt(1, id);
           rs = ps.executeQuery();
           Transaction transaction = null;
           if(rs.next()){
               transaction = new Transaction();
               transaction.setId(rs.getInt("id"));
               transaction.setUsuario_id(rs.getInt("usuario_id"));
               transaction.setCrypto_id(rs.getInt("crypto_id"));
               transaction.setTipo(rs.getString("tipo"));
               transaction.setCantidad(rs.getDouble("cantidad"));
               transaction.setPrecio_unitario(rs.getDouble("precio_unitario"));
               transaction.setFecha(rs.getString("total"));
               transaction.setTotal(rs.getDouble("fecha"));
           }
           
           rs.close();
           ps.close();         
           return transaction;       
        }catch(SQLException e){
            System.out.println("Error al encontrar TRANSACCION: "+ e.getMessage());
            return null;
        }
    }
    
    public ArrayList<Transaction> findByUserId(int usuario_id){
         try{    
           PreparedStatement ps;
           ResultSet rs;
           ps = getDbpointer().prepareStatement("SELECT * FROM transacciones WHERE usuario_id = ? ORDER BY fecha DESC");
           ps.setInt(1, usuario_id);
           rs = ps.executeQuery();
           ArrayList<Transaction>transaction = new ArrayList<>();
           while(rs.next()){
               transaction.add(new Transaction(rs.getInt("id"),rs.getInt("usuario_id"),rs.getInt("crypto_id"), rs.getString("tipo")
               ,rs.getDouble("cantidad"),rs.getDouble("precio_unitario"),rs.getString("fecha"),rs.getDouble("total")));
           }
           
           rs.close();
           ps.close();
           
           return transaction;
           
            
        }catch(SQLException e){
            System.out.println("Error al encontrar TRANSACCION por ID: "+ e.getMessage());
            return null;
        }       
    }
    
    public ArrayList<Transaction> getAll(){
        try{    
           PreparedStatement ps;
           ResultSet rs;
           ps = getDbpointer().prepareStatement("SELECT * FROM transacciones ORDER BY fecha DESC");
           rs = ps.executeQuery();
           ArrayList<Transaction>transaction = new ArrayList<>();
           while(rs.next()){
               transaction.add(new Transaction(rs.getInt("id"),rs.getInt("usuario_id"),rs.getInt("crypto_id"), rs.getString("tipo")
               ,rs.getDouble("cantidad"),rs.getDouble("precio_unitario"),rs.getString("fecha"),rs.getDouble("total")));
           }
           
           rs.close();
           ps.close();
           
           return transaction;
           
            
        }catch(SQLException e){
            System.out.println("Error al encontrar TRANSACCIONES "+ e.getMessage());
            return null;
        }  
    }
    
    public ArrayList<VolumeData> getTradingVolume(){
        try{    
           PreparedStatement ps;  
           ResultSet rs;
           ps = getDbpointer().prepareStatement("SELECT u.nombre,SUM(t.total) AS volumen FROM transacciones t"
                   + " INNER JOIN usuarios u ON t.usuario_id = u.id GROUP BY u.nombre ORDER BY volumen DESC");
           rs = ps.executeQuery();
           ArrayList<VolumeData> volumenes = new ArrayList<>();
           while(rs.next()){
               volumenes.add(new VolumeData(rs.getString(1), rs.getDouble(2)));
           }
           ps.close();     
           rs.close();
           return volumenes;
        }catch(SQLException e){
            System.out.println("Error al encontrar TRANSACCIONES "+ e.getMessage());
            return null;
        }  
    }
}
