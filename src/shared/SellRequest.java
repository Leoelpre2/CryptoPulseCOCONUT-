
package shared;


public class SellRequest {
    private int userId;
    private int cryptoId;
    private double cantidad;

    public SellRequest(int userId, int cryptoId, double cantidad) {
        this.userId = userId;
        this.cryptoId = cryptoId;
        this.cantidad = cantidad;
    }
    
    public SellRequest(){
        
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getCryptoId() {
        return cryptoId;
    }

    public void setCryptoId(int cryptoId) {
        this.cryptoId = cryptoId;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }
    
    
}
