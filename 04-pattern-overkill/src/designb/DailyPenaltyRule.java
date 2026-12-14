package designb;

import billing.Bill;
import billing.Trace;

/** DESAIN B - akhirnya, di file keempat, rumusnya muncul. */
public class DailyPenaltyRule implements PenaltyRule {

    @Override
    public double apply(Bill bill, int days) {
        Trace.step("DailyPenaltyRule.java", "akhirnya: amount x 1% x days  <-- rumusnya ketemu");
        return bill.amount() * 0.01 * days;
    }
}
