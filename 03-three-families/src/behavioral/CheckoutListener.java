package behavioral;

/**
 * INTERFACE: aturan yang harus diikuti setiap perilaku.
 */
public interface CheckoutListener {

    void onCheckout(String orderId);

    String name();
}
