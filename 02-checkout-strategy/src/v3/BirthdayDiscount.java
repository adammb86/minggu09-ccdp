package v3;

/**
 * BUKTI "diskon baru = satu class baru".
 *
 * File ini ditambahkan paling akhir. Tidak ada satu pun baris di
 * CheckoutService, DiscountStrategy, atau diskon lain yang ikut diubah.
 * Bandingkan dengan v2, yang mengharuskan method total() dibedah ulang.
 */
public class BirthdayDiscount implements DiscountStrategy {

    @Override
    public double apply(double subtotal) {
        return subtotal * 0.85;
    }

    @Override
    public String name() {
        return "Ulang tahun 15%";
    }
}
