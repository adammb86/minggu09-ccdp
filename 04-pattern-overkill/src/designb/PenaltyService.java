package designb;

import billing.Bill;
import billing.Trace;

/**
 * DESAIN B (slide 20) - empat tipe untuk hasil yang sama persis dengan Desain A.
 *
 * <pre>
 *   PenaltyService ---> PenaltyRuleFactory ---creates---> «interface» PenaltyRule
 *   -factory                                                      ^
 *   +fee(bill, days)                                      DailyPenaltyRule
 * </pre>
 */
public class PenaltyService {

    private final PenaltyRuleFactory factory = new PenaltyRuleFactory();

    public double fee(Bill bill, int days) {
        Trace.step("PenaltyService.java", "panggil factory.create()");
        PenaltyRule rule = factory.create();
        Trace.step("PenaltyRule.java", "interface, tidak ada logika; cari implementasinya");
        return rule.apply(bill, days);
    }

    /** Dipakai nanti, saat aturan kedua benar-benar datang. */
    public double fee(Bill bill, int days, PenaltyRule rule) {
        return rule.apply(bill, days);
    }
}
