package v3;

import shop.Cart;

/**
 * VERSI 3 (slide 13) - CheckoutService hanya memegang satu DiscountStrategy.
 *
 * <pre>
 *   CheckoutService ---has---> «interface» DiscountStrategy
 *                                        ^
 *          MemberDiscount / FlashSaleDiscount / NewUserDiscount / BirthdayDiscount
 * </pre>
 *
 * Tidak ada if/else di sini, dan tidak akan pernah ada lagi:
 * menambah aturan tidak menyentuh file ini.
 */
public class CheckoutService {

    private final DiscountStrategy discount;

    public CheckoutService(DiscountStrategy discount) {
        this.discount = discount;
    }

    public double total(Cart cart) {
        return discount.apply(cart.subtotal());
    }

    public String discountName() {
        return discount.name();
    }
}
