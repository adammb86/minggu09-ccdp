package behavioral;

/** CONCRETE BEHAVIOR. */
public class StatisticListener implements CheckoutListener {

    @Override
    public void onCheckout(String orderId) {
        System.out.println("      [statistik] catat transaksi " + orderId);
    }

    @Override
    public String name() {
        return "statistik";
    }
}
