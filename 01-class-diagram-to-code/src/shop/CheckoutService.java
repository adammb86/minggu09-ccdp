package shop;

/**
 * Class ini memperlihatkan perbedaan dua panah yang paling sering tertukar.
 *
 * <ul>
 *   <li>ASSOCIATION (tegas): discount dan notifier disimpan sebagai field (has-a).</li>
 *   <li>DEPENDENCY (putus-putus): Cart hanya muncul sebagai parameter method (uses).</li>
 * </ul>
 */
public class CheckoutService {

    // has  -> field  -> garis tegas
    private final DiscountStrategy discount;
    private final Notification notifier;

    public CheckoutService(DiscountStrategy discount, Notification notifier) {
        this.discount = discount;
        this.notifier = notifier;
    }

    // uses -> parameter -> garis putus-putus
    public double total(Cart cart) {
        double sub = cart.subtotal();
        double total = discount.apply(sub);
        notifier.send("Checkout berhasil, total " + Rupiah.of(total));
        return total;
    }
}
