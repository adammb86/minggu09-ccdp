package designb;

import billing.Bill;
import billing.Trace;

/**
 * Aturan KEDUA, baru benar-benar diminta satu tahun kemudian:
 * akhir pekan dihitung setengah.
 *
 * Begitu class ini ada, Desain B berhenti menjadi berlebihan.
 * Pelajarannya bukan "abstraksi itu jahat", melainkan "waktunya yang salah".
 */
public class WeekendPenaltyRule implements PenaltyRule {

    @Override
    public double apply(Bill bill, int days) {
        Trace.step("WeekendPenaltyRule.java", "hari kerja penuh, akhir pekan setengah");
        int weekdays = days - days / 7;
        int weekend = days / 7;
        return bill.amount() * 0.01 * (weekdays + weekend * 0.5);
    }
}
