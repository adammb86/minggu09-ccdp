package v3;

public class NewUserDiscount implements DiscountStrategy {

    @Override
    public double apply(double subtotal) {
        return Math.max(0, subtotal - 5000);
    }

    @Override
    public String name() {
        return "User baru -Rp5.000";
    }
}
