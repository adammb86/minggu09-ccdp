package designa;

import billing.Bill;
import billing.Trace;

/**
 * DESAIN A (slide 20) - satu method.
 *
 * Aturan denda hanya satu: 1% per hari, dan tidak ada rencana berubah.
 */
public class LateFeeCalculator {

    public double calculate(Bill bill, int days) {
        Trace.step("LateFeeCalculator.java", "amount x 1% x days  <-- rumusnya ketemu");
        return bill.amount() * 0.01 * days;
    }
}
