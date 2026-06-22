
package models;


public class Crypto {
    private int id;
    private String simbolo;
    private String nombre;
    private double precio_actual;

    public Crypto(int id, String simbolo, String nombre, double precio_actual) {
        this.id = id;
        this.simbolo = simbolo;
        this.nombre = nombre;
        this.precio_actual = precio_actual;
    }

    public Crypto() {
        
    }

    @Override
    public String toString() {
        return "Crypto{" + "id=" + id + ", simbolo=" + simbolo + ", nombre=" + nombre + ", precio_actual=" + precio_actual + '}';
    }
    
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public void setSimbolo(String simbolo) {
        this.simbolo = simbolo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio_actual() {
        return precio_actual;
    }

    public void setPrecio_actual(double precio_actual) {
        this.precio_actual = precio_actual;
    }
    
    
    
    
}
