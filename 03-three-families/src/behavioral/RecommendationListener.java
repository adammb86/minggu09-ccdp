package behavioral;

/** CONCRETE BEHAVIOR. */
public class RecommendationListener implements CheckoutListener {

    @Override
    public void onCheckout(String orderId) {
        System.out.println("      [rekomendasi] perbarui saran produk dari " + orderId);
    }

    @Override
    public String name() {
        return "rekomendasi";
    }
}
