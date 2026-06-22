
package models;

public class WalletItem {
    private int usuario_id;
    private int crypto_id;
    private double cantidad;

    public WalletItem(int usuario_id, int crypto_id, double cantidad) {
        this.usuario_id = usuario_id;
        this.crypto_id = crypto_id;
        this.cantidad = cantidad;
    }

    
    public WalletItem(){
        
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

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }
    
    
    
}
