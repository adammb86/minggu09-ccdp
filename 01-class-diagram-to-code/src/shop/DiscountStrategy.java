package shop;

/**
 * Kotak khusus «interface»: hanya berisi tanda tangan method, tanpa kode di dalamnya.
 */
public interface DiscountStrategy {

    double apply(double subtotal);

    String label();
}
