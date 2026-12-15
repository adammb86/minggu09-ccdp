package week05;

import after.PencetakLabel;
import after.PencetakLabelPalsu;
import after.PencetakLabelVendor;
import after.PendengarRekomendasi;
import after.PendengarStatistik;
import after.PendengarStok;
import after.PengirimFactory;
import perpustakaan.Anggota;
import perpustakaan.Buku;
import perpustakaan.Denda;

/**
 * Project 05 - Tugas Self Reflection: sistem perpustakaan (slide 25-29).
 *
 * Program ini TIDAK memberi jawaban tugas. Ia menyiapkan bahannya:
 * menjalankan kode bermasalah, membuktikan bug kanal Telegram,
 * lalu memperlihatkan satu kemungkinan versi perbaikan untuk dibandingkan.
 */
public class Main {

    private static Anggota anggota() {
        return new Anggota("Dewi", "dewi@mail.com", "081234567890", "@dewi");
    }

    public static void main(String[] args) {
        header("PROJECT 05 - SELF REFLECTION: SISTEM PERPUSTAKAAN");

        versiBefore();
        case2Telegram();
        versiAfter();
        telegramDiVersiAfter();
        yangTidakDiubah();
        bahanJawaban();
    }

    private static void versiBefore() {
        section("VERSI BEFORE - method pinjam() pada slide 25");
        before.LayananPeminjaman layanan = new before.LayananPeminjaman();
        layanan.pinjam(anggota(), new Buku("BK-001", "Clean Code"), "email");
        System.out.println();
        System.out.println("  Tiga bagian yang membuat perubahan jadi sulit:");
        System.out.println("    MASALAH 1  blok if kanal + new, disalin juga ke kembalikan()");
        System.out.println("               akar: satu kebutuhan (kanal) tersebar di dua tempat");
        System.out.println("               keluarga: CREATIONAL");
        System.out.println("    MASALAH 2  LabelRequest + VendorLabelClient dipanggil langsung");
        System.out.println("               akar: detail pihak ketiga bocor ke logika kita");
        System.out.println("               keluarga: STRUCTURAL");
        System.out.println("    MASALAH 3  stok, statistik, rekomendasi dipanggil berurutan di sini");
        System.out.println("               akar: satu method memegang semua efek samping");
        System.out.println("               keluarga: BEHAVIORAL");
    }

    private static void case2Telegram() {
        section("CASE 2 - PERPUSTAKAAN MENAMBAH KANAL TELEGRAM");
        System.out.println("  Developer menambahkan cabang telegram... di pinjam() saja.");
        System.out.println();
        before.LayananPeminjaman layanan = new before.LayananPeminjaman();
        Anggota dewi = anggota();
        Buku buku = new Buku("BK-002", "Refactoring");

        layanan.pinjam(dewi, buku, "telegram");
        System.out.println("      (berhasil)");
        System.out.println();
        layanan.kembalikan(dewi, buku, "telegram");
        System.out.println("      ^ tidak ada notifikasi apa pun di atas baris stok.");
        System.out.println();
        System.out.println("  Tidak ada error. Tidak ada exception. Test lama tetap hijau.");
        System.out.println("  Anggota pengguna Telegram hanya tidak pernah diberi tahu");
        System.out.println("  bahwa bukunya sudah dikembalikan.");
        System.out.println();
        System.out.println("  Prinsip: satu perubahan kebutuhan seharusnya mengubah satu tempat.");
        System.out.println("  Di sini satu kebutuhan menyentuh dua tempat, dan satu di antaranya terlupa.");
    }

    private static void versiAfter() {
        section("VERSI AFTER - tiga masalah, tiga keluarga");
        System.out.println("    Creational : PengirimFactory  -> «interface» Pengirim");
        System.out.println("    Structural : PencetakLabel    <|.. PencetakLabelVendor");
        System.out.println("    Behavioral : PeristiwaPeminjaman (stok, statistik, rekomendasi)");
        System.out.println();

        after.LayananPeminjaman layanan = layananAfter(new PencetakLabelVendor());
        System.out.println("  pendengar terdaftar: " + layanan.pendengarTerdaftar());
        System.out.println();
        layanan.pinjam(anggota(), new Buku("BK-003", "Design Patterns"), "whatsapp");
    }

    private static void telegramDiVersiAfter() {
        section("CASE 2 DI VERSI AFTER - kanal Telegram");
        System.out.println("  File yang ditambah : after/PengirimTelegram.java");
        System.out.println("  File yang diubah   : after/PengirimFactory.java (satu baris)");
        System.out.println("  LayananPeminjaman  : tidak disentuh");
        System.out.println();
        after.LayananPeminjaman layanan = layananAfter(new PencetakLabelVendor());
        Anggota dewi = anggota();
        Buku buku = new Buku("BK-004", "The Pragmatic Programmer");
        layanan.pinjam(dewi, buku, "telegram");
        System.out.println();
        layanan.kembalikan(dewi, buku, "telegram");
        System.out.println();
        System.out.println("  Kedua method ikut benar sekaligus, karena kanal hanya didaftarkan");
        System.out.println("  di satu tempat. Itulah bunyi \"satu perubahan, satu tempat\".");

        System.out.println();
        System.out.println("  Bonus wrapper: saat unit test, vendor label tidak perlu dipanggil.");
        PencetakLabelPalsu palsu = new PencetakLabelPalsu();
        layananAfter(palsu).pinjam(dewi, new Buku("BK-005", "Buku Uji"), "email");
        System.out.println("      jumlah pemanggilan cetak yang tercatat: " + palsu.jumlahCetak());
    }

    private static void yangTidakDiubah() {
        section("YANG SENGAJA TIDAK DIUBAH");
        Denda denda = new Denda();
        System.out.println("  Aturan denda tetap satu method biasa:");
        System.out.println("    class Denda { double hitung(int hariTerlambat) { ... } }");
        System.out.printf("    contoh: 3 hari terlambat = Rp%,.0f%n", denda.hitung(3));
        System.out.println();
        System.out.println("  Alasannya: hanya ada satu aturan dan tidak ada rencana berubah");
        System.out.println("  (Case 3 nomor 3). Tidak semua bagian kode harus menjadi pattern.");
    }

    private static void bahanJawaban() {
        section("BAHAN UNTUK EMPAT TASK TUGAS");
        System.out.println("  Case 1 - isi tabel: (1) potongan kode  (2) akar masalah  (3) keluarga");
        System.out.println("           tiga kandidatnya sudah ditandai di before/LayananPeminjaman.java");
        System.out.println();
        System.out.println("  Case 2 - hitung sendiri: berapa tempat berubah di versi before,");
        System.out.println("           dan apa yang salah jika hanya satu yang diperbarui.");
        System.out.println("           Program ini sudah memperlihatkan akibatnya di atas.");
        System.out.println();
        System.out.println("  Case 3 - nilai lima rencana. Pakai project 06 sebagai alat bantu,");
        System.out.println("           dan empat pertanyaan slide 23 sebagai dasar.");
        System.out.println();
        System.out.println("  Case 4 - tulis prompt yang lebih baik dan cara mereviewnya.");
        System.out.println("           Contoh pembanding ada di project 06.");
        System.out.println();
        System.out.println("  Catatan: versi after di sini hanya SATU kemungkinan jawaban.");
        System.out.println("  Yang dinilai adalah alasan Anda, bukan kemiripan dengan kode ini.");
    }

    private static after.LayananPeminjaman layananAfter(PencetakLabel pencetak) {
        return new after.LayananPeminjaman(new PengirimFactory(), pencetak)
                .daftarkan(new PendengarStok())
                .daftarkan(new PendengarStatistik())
                .daftarkan(new PendengarRekomendasi());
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
