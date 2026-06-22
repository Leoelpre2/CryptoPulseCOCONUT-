
package orders;


public class SellOrder extends Order{
    public SellOrder(int userId, int cryptoId, double amount) {
        super(userId, cryptoId, amount);
    }

    @Override
    public String getOrderType() {
        return "VENTA";
    }
}
