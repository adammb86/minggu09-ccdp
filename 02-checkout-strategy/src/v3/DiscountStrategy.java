package v3;

/**
 * VERSI 3 (slide 13) - satu kontrak untuk semua aturan diskon.
 * Pemanggil hanya mengenal interface ini, bukan class konkretnya.
 */
public interface DiscountStrategy {

    double apply(double subtotal);

    String name();
}
