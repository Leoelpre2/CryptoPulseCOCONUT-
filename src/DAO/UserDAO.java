
package DAO;

import database.*;
import models.*; 

import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.Connection;
public class UserDAO extends DatabaseConnection{
    public UserDAO(){
        super();
    }

    public UserDAO(Connection connection){
        super(connection);
    }
    
    
    public void createUser(User us){
        try{
           PreparedStatement ps;
           ps = getDbpointer().prepareStatement("INSERT INTO usuarios(nombre, saldo_fiat) values (?,?)");
           int saldoInicial = 1000;
           ps.setString(1,us.getNombre());
           ps.setInt(2,saldoInicial);      
           ps.executeUpdate(); 
           ps.close();
        }catch(SQLException e){
            System.out.println("Error al crear usuario: " + e.getMessage());
        }
    }
    
    
    public User findById(int id){
        try{    
           PreparedStatement ps;
           ResultSet rs;
           ps = getDbpointer().prepareStatement("SELECT * FROM usuarios WHERE id = ?");
           ps.setInt(1, id);
           rs = ps.executeQuery();
           User us = null;
           if(rs.next()){
               us = new User();
               us.setId(rs.getInt("id"));
               us.setNombre(rs.getString("nombre"));
               us.setSaldo_fiat(rs.getDouble("saldo_fiat"));
           }      
           rs.close();
           ps.close();    
           return us;
            
        }catch(SQLException e){
            System.out.println("Error al encontrar usuario por ID: "+ e.getMessage());
            return null;
        }
    }
    
    
    public User findByName(String nombre){
        try{    
           PreparedStatement ps;
           ResultSet rs;
           ps = getDbpointer().prepareStatement("SELECT * FROM usuarios WHERE nombre = ?");
           ps.setString(1, nombre);
           rs = ps.executeQuery();
           User us = null;
           if(rs.next()){
               us = new User();
               us.setId(rs.getInt("id"));
               us.setNombre(rs.getString("nombre"));
               us.setSaldo_fiat(rs.getDouble("saldo_fiat"));
           }     
           rs.close();
           ps.close();     
           return us;
        }catch(SQLException e){
            System.out.println("Error al encontrar usuario por NOMBRE: "+ e.getMessage());
            return null;
        }
    }
    
    public boolean updateBalance(int id, double balance){
        try{    
           PreparedStatement ps;
           ps = getDbpointer().prepareStatement("UPDATE usuarios SET saldo_fiat = ? WHERE id = ?");
           ps.setDouble(1, balance);
           ps.setInt(2, id);
           ps.executeUpdate();
           ps.close();
           return true;
        }catch(SQLException e){
            System.out.println("Error al actualizar la economia del usuario XDn't "+ e.getMessage());
            return false;
        }   
    }

}
