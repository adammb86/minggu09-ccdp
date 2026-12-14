package shop;

/**
 * INHERITANCE (garis tegas + segitiga kosong): PremiumCart --is a--&gt; Cart.
 * Penyebab panahnya: kata kunci extends.
 */
public class PremiumCart extends Cart {

    @Override
    public double subtotal() {
        // Anggota premium mendapat pembulatan ke bawah per 1000 rupiah.
        double sub = super.subtotal();
        return Math.floor(sub / 1000) * 1000;
    }
}
