package week04;

import billing.Bill;
import billing.Trace;
import designa.LateFeeCalculator;
import designb.DailyPenaltyRule;
import designb.PenaltyRule;
import designb.PenaltyService;
import designb.WeekendPenaltyRule;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

/**
 * Project 04 - Kapan sebuah pattern berlebihan (slide 20-21, 23).
 *
 * Satu aturan denda: 1% per hari, tanpa rencana berubah.
 * Desain A: satu method. Desain B: empat tipe. Hasilnya identik.
 */
public class Main {

    public static void main(String[] args) {
        header("PROJECT 04 - KAPAN PATTERN BERLEBIHAN (YAGNI)");

        hasilSama();
        jejakBaca();
        hitungFile();
        empatBiaya();
        kapanLayak();
        empatPertanyaan();

        System.out.println();
        System.out.println("YAGNI: jangan membangun untuk perubahan yang belum datang.");
        System.out.println("Tapi itu bukan izin untuk kode berantakan: refactor saat perubahannya tiba.");
    }

    private static void hasilSama() {
        section("1. KEDUA DESAIN MENGHASILKAN ANGKA YANG SAMA");
        LateFeeCalculator a = new LateFeeCalculator();
        PenaltyService b = new PenaltyService();

        System.out.printf("  %-18s %8s %14s %14s %8s%n", "TAGIHAN", "HARI", "DESAIN A", "DESAIN B", "SAMA?");
        for (Bill bill : List.of(new Bill("INV-1", 150_000), new Bill("INV-2", 980_000))) {
            for (int days : new int[]{1, 7, 30}) {
                Trace.reset();
                double feeA = a.calculate(bill, days);
                double feeB = b.fee(bill, days);
                System.out.printf("  %-18s %8d %14s %14s %8s%n",
                        bill.id() + " (" + fmt(bill.amount()) + ")", days,
                        fmt(feeA), fmt(feeB), Math.abs(feeA - feeB) < 0.001 ? "ya" : "TIDAK");
            }
        }
        System.out.println();
        System.out.println("  Tidak ada satu pun perilaku yang bertambah. Yang bertambah hanya kode.");
    }

    private static void jejakBaca() {
        section("2. TUGAS: CARI DI MANA DENDA 1% DIHITUNG (slide 21)");
        Bill bill = new Bill("INV-9", 200_000);

        Trace.reset();
        new LateFeeCalculator().calculate(bill, 10);
        Trace.print("DESAIN A:");
        int stepA = Trace.count();

        System.out.println();
        Trace.reset();
        new PenaltyService().fee(bill, 10);
        Trace.print("DESAIN B:");
        int stepB = Trace.count();

        System.out.println();
        System.out.printf("  Desain A: %d langkah. Desain B: %d langkah. Selisih %dx lipat.%n",
                stepA, stepB, stepB / Math.max(1, stepA));
    }

    private static void hitungFile() {
        section("3. UKURAN KODE SECARA HARFIAH");
        Stat a = scan(Path.of("src", "designa"), List.of());
        Stat b = scan(Path.of("src", "designb"), List.of("WeekendPenaltyRule.java"));

        if (a.files == 0 && b.files == 0) {
            System.out.println("  (jalankan lewat ./run.sh dari folder project agar src/ terbaca)");
            return;
        }
        System.out.printf("  %-12s %8s %8s %10s%n", "DESAIN", "FILE", "BARIS", "TIPE BARU");
        System.out.printf("  %-12s %8d %8d %10d%n", "A", a.files, a.lines, a.files);
        System.out.printf("  %-12s %8d %8d %10d%n", "B", b.files, b.lines, b.files);
        System.out.println();
        System.out.println("  Tipe yang harus dibaca, diuji, dan dirawat:");
        a.names.forEach(n -> System.out.println("    A: " + n));
        b.names.forEach(n -> System.out.println("    B: " + n));
    }

    private static void empatBiaya() {
        section("4. BIAYA SETIAP LAPISAN TAMBAHAN");
        biaya("Read", "lebih banyak file yang dibuka sebelum menemukan pekerjaan sebenarnya");
        biaya("Maintain", "setiap interface dan class harus diuji dan dijaga tetap hidup");
        biaya("Learn", "rekan tim harus paham patternnya dulu sebelum berani mengedit");
        biaya("Guess", "tebakan tentang masa depan bisa salah, lalu jadi penghalang");
    }

    private static void biaya(String nama, String isi) {
        System.out.printf("  %-10s: %s%n", nama, isi);
    }

    private static void kapanLayak() {
        section("5. SATU TAHUN KEMUDIAN: ATURAN KEDUA BENAR-BENAR DATANG");
        System.out.println("  Kebutuhan baru: akhir pekan dihitung setengah.");
        System.out.println();
        Bill bill = new Bill("INV-10", 1_000_000);
        PenaltyService service = new PenaltyService();
        PenaltyRule harian = new DailyPenaltyRule();
        PenaltyRule akhirPekan = new WeekendPenaltyRule();

        Trace.reset();
        System.out.printf("    aturan harian     (14 hari) = %s%n", fmt(service.fee(bill, 14, harian)));
        System.out.printf("    aturan akhir pekan(14 hari) = %s%n", fmt(service.fee(bill, 14, akhirPekan)));
        System.out.println();
        System.out.println("  Sekarang Desain B menang: aturan kedua = satu class baru.");
        System.out.println("  Desain A harus membedah LateFeeCalculator dan menambah if di dalamnya.");
        System.out.println();
        System.out.println("  Jadi pelajarannya bukan \"abstraksi itu jahat\",");
        System.out.println("  melainkan \"abstraksi yang dipasang sebelum waktunya\".");
        System.out.println("  Dan memasangnya belakangan ternyata murah: extract interface, selesai.");
    }

    private static void empatPertanyaan() {
        section("6. EMPAT PERTANYAAN SEBELUM MENAMBAH LAPISAN (slide 23)");
        tanya("1 Masalah apa yang diselesaikan lapisan ini hari ini?",
                "Tidak ada. Aturannya satu dan tidak pernah berubah.");
        tanya("2 Perubahan spesifik mana yang jadi lebih mudah?",
                "Tidak ada yang direncanakan, jadi tidak ada yang lebih mudah.");
        tanya("3 Apakah versi lebih sederhana sudah cukup?",
                "Cukup. Satu method calculate().");
        tanya("4 Seberapa sulit menambah lapisan ini nanti?",
                "Mudah. Extract interface saat aturan kedua muncul.");
        System.out.println();
        System.out.println("  Putusan: lewati dulu patternnya.");
    }

    private static void tanya(String q, String a) {
        System.out.println("  " + q);
        System.out.println("      -> " + a);
    }

    private record Stat(int files, int lines, List<String> names) {
    }

    private static Stat scan(Path dir, List<String> exclude) {
        if (!Files.isDirectory(dir)) {
            return new Stat(0, 0, List.of());
        }
        int files = 0;
        int lines = 0;
        List<String> names = new ArrayList<>();
        try (Stream<Path> stream = Files.walk(dir)) {
            List<Path> javaFiles = stream
                    .filter(p -> p.toString().endsWith(".java"))
                    .filter(p -> !exclude.contains(p.getFileName().toString()))
                    .sorted(Comparator.comparing(Path::toString))
                    .toList();
            for (Path file : javaFiles) {
                files++;
                lines += Files.readAllLines(file).size();
                names.add(file.getFileName().toString());
            }
        } catch (IOException e) {
            return new Stat(0, 0, List.of());
        }
        return new Stat(files, lines, names);
    }

    private static String fmt(double amount) {
        return String.format("Rp%,.0f", amount);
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
