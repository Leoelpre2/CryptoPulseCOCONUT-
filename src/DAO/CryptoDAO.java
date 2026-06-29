
package DAO;
import database.*;
import java.util.ArrayList;
import models.Crypto;

import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.Connection;
public class CryptoDAO extends DatabaseConnection{
    
    public CryptoDAO(){
        super();
    }

    public CryptoDAO(Connection connection){
        super(connection);
    }
    
    public ArrayList<Crypto> getAll(){
        try{    
           PreparedStatement ps;
           ResultSet rs;
           ps = getDbpointer().prepareStatement("SELECT * FROM criptomonedas");
           rs = ps.executeQuery();
           ArrayList<Crypto> cryptos = new ArrayList<>();
           while(rs.next()){
              cryptos.add(new Crypto(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDouble(4)));
           }   
           rs.close();
           ps.close();
           return cryptos;
            
        }catch(SQLException e){
            System.out.println("Error al encontrar CRYPTOS: "+ e.getMessage());
            return null;
        }
    }
    
    public Crypto findById(int id){
        try{    
           PreparedStatement ps;
           ResultSet rs;
           ps = getDbpointer().prepareStatement("SELECT * FROM criptomonedas WHERE id = ?");
           ps.setInt(1, id);
           rs = ps.executeQuery();
           Crypto crypto = null;
           if(rs.next()){
               crypto = new Crypto();
               crypto.setId(rs.getInt("id"));
               crypto.setSimbolo(rs.getString("simbolo"));
               crypto.setNombre(rs.getString("nombre"));
               crypto.setPrecio_actual(rs.getDouble("precio_actual"));
           }
           
           rs.close();
           ps.close();
           
           return crypto;
            
        }catch(SQLException e){
            System.out.println("Error al encontrar CRYPTO por ID: "+ e.getMessage());
            return null;
        }
    }
    
    public Crypto findBySimbol(String simbol){
        try{    
           PreparedStatement ps;
           ResultSet rs;
           ps = getDbpointer().prepareStatement("SELECT * FROM criptomonedas WHERE simbolo = ?");
           ps.setString(1, simbol);
           rs = ps.executeQuery();
           Crypto crypto = null;
           if(rs.next()){
               crypto = new Crypto();
               crypto.setId(rs.getInt("id"));
               crypto.setSimbolo(rs.getString("simbolo"));
               crypto.setNombre(rs.getString("nombre"));
               crypto.setPrecio_actual(rs.getDouble("precio_actual"));
           }     
           rs.close();
           ps.close();     
           return crypto;    
        }catch(SQLException e){
            System.out.println("Error al encontrar CRYPTO por SIMBOLO: "+ e.getMessage());
            return null;
        }
    }
    
    public boolean updatePrice(int id, double newPrice){
        try{    
           PreparedStatement ps;
           ps = getDbpointer().prepareStatement("UPDATE criptomonedas SET precio_actual = ? WHERE id = ?");
           ps.setDouble(1, newPrice);
           ps.setInt(2, id);
           ps.executeUpdate();
           System.out.println(
    "Actualizado: " +
    id +
    " -> " +
    newPrice
);
           ps.close();
           return true;
        }catch(SQLException e){
            System.out.println("Error al actualizar precios: "+ e.getMessage());
            return false;
        }
    }
    
}
