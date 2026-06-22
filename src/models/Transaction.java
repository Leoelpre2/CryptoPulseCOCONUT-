
package models;

public class Transaction {
    private int id;
    private int usuario_id;
    private int crypto_id;
    private String tipo;
    private double cantidad;
    private double precio_unitario;
    private String fecha;
    private double total;

    public Transaction(int id, int usuario_id, int crypto_id, String tipo, double cantidad, double precio_unitario, String fecha, double total) {
        this.id = id;
        this.usuario_id = usuario_id;
        this.crypto_id = crypto_id;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.precio_unitario = precio_unitario;
        this.fecha = fecha;
        this.total = total;
    }

    public Transaction(){
        
    }

    @Override
    public String toString() {
        return "Transaction{" 
                + "id=" + id 
                + ", usuario_id=" + usuario_id
                + ", crypto_id=" + crypto_id
                + ", tipo=" + tipo
                + ", cantidad="+ cantidad
                + ", precio_unitario=" + precio_unitario
                + ", fecha=" + fecha + '}';
    }
    
    
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUsuario_id() {
        return usuario_id;
    }

    public void setUsuario_id(int usuario_id) {
        this.usuario_id = usuario_id;
    }

    public int getCrypto_id() {
        return crypto_id;
    }

    public void setCrypto_id(int crypto_id) {
        this.crypto_id = crypto_id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio_unitario() {
        return precio_unitario;
    }

    public void setPrecio_unitario(double precio_unitario) {
        this.precio_unitario = precio_unitario;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
    
    
}
