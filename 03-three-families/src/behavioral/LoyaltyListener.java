package behavioral;

/**
 * CONCRETE BEHAVIOR yang ditambahkan belakangan, tanpa mengubah CheckoutServiceAfter.
 */
public class LoyaltyListener implements CheckoutListener {

    @Override
    public void onCheckout(String orderId) {
        System.out.println("      [loyalty] tambah poin dari " + orderId);
    }

    @Override
    public String name() {
        return "loyalty";
    }
}
