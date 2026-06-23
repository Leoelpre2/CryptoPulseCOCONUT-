
package shared;


public class OrderRequest {
    private int userId;
    private int cryptoId;
    private double amount;

    public OrderRequest(int userId, int cryptoId, double amount) {
        this.userId = userId;
        this.cryptoId = cryptoId;
        this.amount = amount;
    }

    public OrderRequest() {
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    
    
    
}
