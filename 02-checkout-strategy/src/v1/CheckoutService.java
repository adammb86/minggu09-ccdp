package v1;

import shop.Cart;

/**
 * VERSI 1 (slide 11) - belum ada diskon.
 *
 * <pre>
 *   CheckoutService - - -uses- - -> Cart ---has 1..*---> Item
 * </pre>
 *
 * Kode ini pendek dan benar. Karena belum ada diskon, tidak ada yang perlu diperbaiki.
 * Menambahkan pattern di titik ini adalah contoh klasik abstraksi terlalu dini.
 */
public class CheckoutService {

    public double total(Cart cart) {
        return cart.subtotal();
    }
}
