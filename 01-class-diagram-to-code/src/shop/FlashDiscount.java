package shop;

/**
 * REALIZATION: FlashDiscount --implements--&gt; «interface» DiscountStrategy.
 */
public class FlashDiscount implements DiscountStrategy {

    @Override
    public double apply(double subtotal) {
        return subtotal * 0.80;
    }

    @Override
    public String label() {
        return "Flash sale 20%";
    }
}
