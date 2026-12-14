package shop;

/** Helper kecil agar angka di terminal mudah dibaca. */
public final class Rupiah {

    private Rupiah() {
    }

    public static String of(double amount) {
        return String.format("Rp%,.0f", amount);
    }
}
