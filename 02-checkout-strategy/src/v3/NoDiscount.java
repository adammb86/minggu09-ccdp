package v3;

/** Pengganti cabang "return sub" di akhir rantai if/else. */
public class NoDiscount implements DiscountStrategy {

    @Override
    public double apply(double subtotal) {
        return subtotal;
    }

    @Override
    public String name() {
        return "Tanpa diskon";
    }
}
