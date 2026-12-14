package designb;

import billing.Trace;

/**
 * DESAIN B - creator yang hanya punya satu pilihan.
 * Sebuah percabangan tanpa cabang.
 */
public class PenaltyRuleFactory {

    public PenaltyRule create() {
        Trace.step("PenaltyRuleFactory.java", "return new DailyPenaltyRule()  (hanya satu pilihan)");
        return new DailyPenaltyRule();
    }
}
