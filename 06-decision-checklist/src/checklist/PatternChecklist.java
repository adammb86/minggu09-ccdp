package checklist;

/**
 * Menjawab empat pertanyaan slide 23 dan memberi putusan KEEP / SKIP,
 * memakai tanda-tanda dari slide 22.
 *
 * Aturannya sederhana dan sengaja transparan: kalau tidak ada satu pun tanda "layak",
 * jawabannya tidak otomatis "tidak boleh selamanya", melainkan "belum sekarang".
 */
public class PatternChecklist {

    public Verdict evaluate(Proposal p) {
        boolean duplicated = p.placesAffected() > 1;
        boolean singleImplNoReason = p.implementations() <= 1
                && !p.neededForTesting()
                && !p.changeAlreadyHappenedOrCertain();

        boolean keep = (duplicated || p.changeAlreadyHappenedOrCertain() || p.neededForTesting())
                && !p.onlyForwardsCalls();

        Verdict verdict = new Verdict(keep);

        // Pertanyaan 1: masalah apa yang diselesaikan hari ini?
        if (duplicated) {
            verdict.answer("1. Hari ini ada " + p.placesAffected()
                    + " tempat yang harus diubah bersamaan. Lapisan ini menyatukannya.");
            verdict.keepBecause("satu perubahan kebutuhan memaksa edit di " + p.placesAffected() + " tempat");
        } else if (p.neededForTesting()) {
            verdict.answer("1. Bagian ini belum bisa diuji tanpa menyentuh layanan sungguhan.");
            verdict.keepBecause("kode menjadi lebih mudah diuji setelah lapisan ini ada");
        } else if (p.changeAlreadyHappenedOrCertain()) {
            verdict.answer("1. Perubahannya sudah dijadwalkan, bukan dikira-kira.");
            verdict.keepBecause("perubahan serupa sudah terjadi atau sudah pasti terjadi");
        } else {
            verdict.answer("1. Tidak ada. Hanya satu tempat, satu implementasi.");
            verdict.skipBecause("tidak ada masalah yang diselesaikan hari ini");
        }

        // Pertanyaan 2: perubahan mana yang jadi lebih mudah?
        if (p.changeAlreadyHappenedOrCertain() || duplicated) {
            verdict.answer("2. Penambahan/penggantian berikutnya cukup satu file baru.");
        } else if (p.neededForTesting()) {
            verdict.answer("2. Menulis unit test berubah dari mustahil menjadi mudah.");
        } else {
            verdict.answer("2. Tidak ada yang direncanakan, jadi tidak ada yang jadi lebih mudah.");
        }

        // Pertanyaan 3: apakah versi lebih sederhana cukup?
        if (singleImplNoReason) {
            verdict.answer("3. Cukup. Satu class atau satu method biasa sudah memadai.");
            verdict.skipBecause("interface dengan satu implementasi tanpa alasan yang jelas");
        } else {
            verdict.answer("3. Tidak. Versi sederhana justru yang sedang bermasalah.");
        }

        // Pertanyaan 4: seberapa sulit menambahkannya nanti?
        verdict.answer("4. Mudah. Lapisan ini bisa diekstrak kapan saja saat kebutuhan kedua muncul.");

        if (p.justInCase()) {
            verdict.skipBecause("alasannya hanya \"siapa tahu nanti perlu\"");
        }
        if (p.onlyForwardsCalls()) {
            verdict.skipBecause("class ini hanya meneruskan panggilan tanpa menambah nilai");
        }

        return verdict;
    }
}
