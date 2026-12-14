package designb;

import billing.Bill;

/**
 * DESAIN B - interface untuk satu aturan.
 * Tidak ada logika sama sekali di sini, tetapi pembaca tetap harus membukanya
 * untuk tahu tanda tangan apply() seperti apa.
 */
public interface PenaltyRule {

    double apply(Bill bill, int days);
}
