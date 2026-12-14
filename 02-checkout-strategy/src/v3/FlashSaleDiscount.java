package v3;

public class FlashSaleDiscount implements DiscountStrategy {

    @Override
    public double apply(double subtotal) {
        return subtotal * 0.80;
    }

    @Override
    public String name() {
        return "Flash sale 20%";
    }
}
