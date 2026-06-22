
package orders;

public class BuyOrder extends Order{
    public BuyOrder(int userId, int cryptoId, double amount) {
        super(userId, cryptoId, amount);
    }

    @Override
    public String getOrderType() {
        return "COMPRA";
    }
}
