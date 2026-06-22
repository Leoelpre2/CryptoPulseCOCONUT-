
package models;


public class User {
    private int id;
    private String nombre;
    private double saldo_fiat;

    public User(int id, String nombre, double saldo_fiat) {
        this.id = id;
        this.nombre = nombre;
        this.saldo_fiat = saldo_fiat;
    }
    
    public User(){
        
    }
    
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSaldo_fiat() {
        return saldo_fiat;
    }

    public void setSaldo_fiat(double saldo_fiat) {
        this.saldo_fiat = saldo_fiat;
    }
    
    
}
