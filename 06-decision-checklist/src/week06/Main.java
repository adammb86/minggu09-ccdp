package week06;

import checklist.PatternChecklist;
import checklist.Proposal;
import checklist.Verdict;

import java.util.List;

/**
 * Project 06 - Menilai usulan abstraksi (slide 22-23 dan Case 3-4 tugas).
 *
 * Program ini bukan oracle. Ia hanya memaksa usulan dinyatakan dalam fakta
 * yang bisa diperiksa: berapa tempat ikut berubah, berapa implementasi yang ada,
 * apakah perubahannya sudah pasti, apakah dibutuhkan untuk testing.
 */
public class Main {

    public static void main(String[] args) {
        header("PROJECT 06 - APAKAH PATTERN INI LAYAK?");

        tandaTanda();
        nilaiCase3();
        promptCase4();
        caraReview();

        System.out.println();
        System.out.println("Putusan boleh berubah seiring waktu. Yang tidak boleh berubah:");
        System.out.println("keputusan harus berangkat dari fakta hari ini, bukan dari nama pattern.");
    }

    private static void tandaTanda() {
        section("TANDA-TANDA (slide 22)");
        System.out.println("  LAYAK ketika:");
        System.out.println("    1. perubahan yang sama sudah pernah terjadi, atau sudah pasti terjadi");
        System.out.println("    2. satu perubahan kebutuhan memaksa edit di beberapa tempat");
        System.out.println("    3. kode menjadi lebih mudah diuji setelah pattern dipakai");
        System.out.println();
        System.out.println("  BERLEBIHAN ketika:");
        System.out.println("    1. interface punya satu implementasi tanpa alasan yang jelas");
        System.out.println("    2. ada hanya untuk \"siapa tahu nanti perlu\"");
        System.out.println("    3. sebuah class hanya meneruskan panggilan tanpa menambah nilai");
    }

    private static void nilaiCase3() {
        section("MENILAI LIMA RENCANA (Case 3 tugas)");

        List<Proposal> proposals = List.of(
                new Proposal("Lapisan Creational untuk kanal notifikasi",
                        "pemilihan kanal sudah terduplikasi di dua method")
                        .placesAffected(2)
                        .implementations(2),

                new Proposal("Wrapper Structural untuk vendor label",
                        "penggantian vendor sudah dijadwalkan semester depan")
                        .placesAffected(1)
                        .implementations(1)
                        .changeAlreadyHappenedOrCertain(true),

                new Proposal("Interface untuk aturan denda",
                        "hanya satu aturan, tidak ada rencana berubah")
                        .placesAffected(1)
                        .implementations(1)
                        .justInCase(true),

                new Proposal("Lapisan Behavioral untuk laporan harian ke banyak penerima",
                        "hanya satu penerima, tidak ada rencana bertambah")
                        .placesAffected(1)
                        .implementations(1)
                        .justInCase(true),

                new Proposal("Interface untuk layanan email",
                        "satu implementasi, tetapi harus bisa diganti saat unit test")
                        .placesAffected(1)
                        .implementations(1)
                        .neededForTesting(true)
        );

        PatternChecklist checklist = new PatternChecklist();
        int no = 1;
        for (Proposal p : proposals) {
            Verdict v = checklist.evaluate(p);
            System.out.println();
            System.out.printf("  [%d] %s%n", no++, p.name());
            System.out.println("      kondisi : " + p.condition());
            System.out.println("      PUTUSAN : " + v.decision());
            for (String answer : v.answers()) {
                System.out.println("        " + answer);
            }
            v.reasonsKeep().forEach(r -> System.out.println("        (+) " + r));
            v.reasonsSkip().forEach(r -> System.out.println("        (-) " + r));
        }

        System.out.println();
        System.out.println("  Perhatikan nomor 5: implementasinya cuma satu, tetap KEEP.");
        System.out.println("  Alasannya bukan masa depan, melainkan kebutuhan testing HARI INI.");
        System.out.println("  Bandingkan dengan nomor 3: sama-sama satu implementasi, tetapi SKIP.");
    }

    private static void promptCase4() {
        section("PROMPT KE AI: BURUK vs BAIK (Case 4 tugas)");
        System.out.println("  BURUK:");
        System.out.println("    \"Terapkan design pattern terbaik pada kode ini.\"");
        System.out.println();
        System.out.println("    Kenapa berisiko:");
        System.out.println("      - tidak menyebut masalah, jadi AI menebak masalahnya");
        System.out.println("      - kata \"terbaik\" mendorong jawaban yang paling rumit, bukan yang paling pas");
        System.out.println("      - tidak ada batasan, jadi lapisan ditambah tanpa rem");
        System.out.println("      - hasilnya tetap jalan, sehingga kelebihannya tidak terlihat saat review");
        System.out.println();
        System.out.println("  BAIK:");
        System.out.println("""
                    "Pada method pinjam(), pemilihan kanal notifikasi (email/whatsapp)
                     terduplikasi di pinjam() dan kembalikan(). Minggu depan kanal
                     Telegram ditambahkan. Tujuan: satu perubahan kanal = satu tempat.
                     Batasan: jangan mengubah tanda tangan publik pinjam(), jangan
                     menambah dependency eksternal, dan jangan menambah abstraksi untuk
                     bagian yang belum berubah (aturan denda tetap satu method).
                     Sertakan alasan tiap class baru dan daftar file yang berubah."
                """);
        System.out.println("  Bedanya: masalah nyata, perubahan yang diantisipasi, batasan, dan bukti.");
    }

    private static void caraReview() {
        section("CARA REVIEW KODE HASIL AI SEBELUM MERGE");
        langkah(1, "Minta daftar file yang dibuat/diubah, lalu cocokkan dengan masalah yang disebut");
        langkah(2, "Untuk tiap lapisan baru, jawab empat pertanyaan slide 23");
        langkah(3, "Hitung jejak baca: berapa file dibuka untuk menemukan satu aturan bisnis");
        langkah(4, "Cari interface dengan satu implementasi, lalu tanya alasannya");
        langkah(5, "Cari class yang hanya meneruskan panggilan, hapus jika tidak menambah nilai");
        langkah(6, "Pastikan perilaku lama tidak berubah (bandingkan keluaran sebelum & sesudah)");
        langkah(7, "Tolak yang beralasan \"siapa tahu nanti\", terima yang beralasan \"sudah terjadi\"");
    }

    private static void langkah(int no, String isi) {
        System.out.printf("  %d. %s%n", no, isi);
    }

    private static void header(String text) {
        System.out.println("=".repeat(78));
        System.out.println(text);
        System.out.println("=".repeat(78));
    }

    private static void section(String text) {
        System.out.println();
        System.out.println("-".repeat(78));
        System.out.println(text);
        System.out.println("-".repeat(78));
    }
}
