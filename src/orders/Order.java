
package orders;

public abstract class Order {
    protected int userId;
    protected int cryptoId;
    protected double amount;

    public Order(int userId, int cryptoId, double amount) {
        this.userId = userId;
        this.cryptoId = cryptoId;
        this.amount = amount;
    }

    public Order() {
        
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
    
    public abstract String getOrderType();
    
}
