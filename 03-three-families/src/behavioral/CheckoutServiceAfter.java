package behavioral;

import java.util.ArrayList;
import java.util.List;

/**
 * CONTEXT: class yang memakai perilaku, tanpa tahu ada berapa dan apa saja.
 * Pesan (message) antar objek di sini adalah pemanggilan onCheckout().
 */
public class CheckoutServiceAfter {

    private final List<CheckoutListener> listeners = new ArrayList<>();

    public CheckoutServiceAfter register(CheckoutListener listener) {
        listeners.add(listener);
        return this;
    }

    public void checkout(String orderId) {
        System.out.println("    checkout(" + orderId + "):");
        for (CheckoutListener listener : listeners) {
            listener.onCheckout(orderId);
        }
    }

    public String registered() {
        return listeners.stream().map(CheckoutListener::name).reduce((a, b) -> a + ", " + b).orElse("-");
    }
}
