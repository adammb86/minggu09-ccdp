package shop;

/**
 * REALIZATION (garis putus-putus + segitiga kosong):
 * MemberDiscount --implements--&gt; «interface» DiscountStrategy.
 */
public class MemberDiscount implements DiscountStrategy {

    @Override
    public double apply(double subtotal) {
        return subtotal * 0.90;
    }

    @Override
    public String label() {
        return "Diskon member 10%";
    }
}
