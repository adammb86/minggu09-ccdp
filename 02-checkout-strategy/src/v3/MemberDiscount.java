package v3;

public class MemberDiscount implements DiscountStrategy {

    @Override
    public double apply(double subtotal) {
        return subtotal * 0.90;
    }

    @Override
    public String name() {
        return "Member 10%";
    }
}
