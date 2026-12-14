package behavioral;

/** CONCRETE BEHAVIOR. */
public class StockListener implements CheckoutListener {

    @Override
    public void onCheckout(String orderId) {
        System.out.println("      [stok] kurangi stok untuk " + orderId);
    }

    @Override
    public String name() {
        return "stok";
    }
}
