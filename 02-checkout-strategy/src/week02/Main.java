package week02;

import shop.Cart;
import shop.Item;
import shop.Rupiah;
import v3.BirthdayDiscount;
import v3.DiscountStrategy;
import v3.FlashSaleDiscount;
import v3.MemberDiscount;
import v3.NewUserDiscount;
import v3.NoDiscount;

/**
 * Project 02 - Online Shop Checkout: dari if/else ke Strategy (slide 9-14 dan 19).
 *
 * Urutan cerita sengaja dipertahankan seperti di slide:
 * masalah dulu, keluarga pattern, baru namanya.
 */
public class Main {

    private static Cart keranjang() {
        return new Cart()
                .add(new Item("Sepatu lari", 450_000))
                .add(new Item("Kaos kaki", 35_000))
                .add(new Item("Botol minum", 65_000));
    }

    public static void main(String[] args) {
        header("PROJECT 02 - ONLINE SHOP CHECKOUT: IF/ELSE -> STRATEGY");

        versi1();
        versi2();
        bugSatuHuruf();
        versi3();
        diskonBaru();
        tesTerpisah();
        tabelPerbandingan();
        abstraction();

        System.out.println();
        System.out.println("Namanya datang terakhir: masalah (satu method memutuskan semuanya)");
        System.out.println("-> keluarga (Behavioral) -> pattern (Strategy).");
    }

    private static void versi1() {
        section("VERSI 1 - belum ada diskon (slide 11)");
        Cart cart = keranjang();
        double total = new v1.CheckoutService().total(cart);
        System.out.println("  class CheckoutService { double total(Cart c) { return c.subtotal(); } }");
        System.out.println("  subtotal = " + Rupiah.of(cart.subtotal())
                + "  ->  total = " + Rupiah.of(total));
        System.out.println();
        System.out.println("  Pendek dan benar. Belum ada diskon, jadi belum ada yang perlu dibenahi.");
        System.out.println("  Memasang pattern di sini = abstraksi terlalu dini.");
    }

    private static void versi2() {
        section("VERSI 2 - marketing minta tiga diskon (slide 12)");
        Cart cart = keranjang();
        v2.CheckoutService service = new v2.CheckoutService();

        System.out.println("  Satu method memutuskan semua perhitungan:");
        System.out.println("""
                      double total(Cart cart, String type) {
                        double sub = cart.subtotal();
                        if      (type.equals("MEMBER"))   return sub * 0.90;
                        else if (type.equals("FLASH"))    return sub * 0.80;
                        else if (type.equals("NEW_USER")) return sub - 5000;
                        return sub;
                      }
                """);
        for (String type : new String[]{"MEMBER", "FLASH", "NEW_USER", "TIDAK_DIKENAL"}) {
            System.out.printf("    type=%-14s total = %s%n", type, Rupiah.of(service.total(cart, type)));
        }
        System.out.println();
        System.out.println("  Kenapa sulit diubah:");
        System.out.println("    1. total() adalah satu-satunya tempat yang dibergantungi semua diskon");
        System.out.println("    2. satu salah ketik bisa merusak diskon yang tadinya benar");
        System.out.println("    3. tidak ada aturan yang bisa diuji sendiri");
        System.out.println("  Akar masalah -> satu class memutuskan cara menghitung harga");
        System.out.println("  Keluarga     -> BEHAVIORAL (memilih perilaku)");
    }

    private static void bugSatuHuruf() {
        section("BUKTI MASALAH 2 - satu huruf merusak diskon lama");
        Cart cart = keranjang();
        v2.CheckoutService service = new v2.CheckoutService();

        System.out.println("  Developer menambah diskon BIRTHDAY, tanpa sengaja mengetik \"MEMBR\".");
        System.out.println("  Tidak ada error compile. Tidak ada exception. Program tetap jalan.");
        System.out.println();
        double sebelum = service.total(cart, "MEMBER");
        double sesudah = service.totalSetelahEditTergesa(cart, "MEMBER");
        System.out.println("    MEMBER sebelum edit : " + Rupiah.of(sebelum));
        System.out.println("    MEMBER setelah edit : " + Rupiah.of(sesudah));
        System.out.println("    BIRTHDAY (fitur baru): "
                + Rupiah.of(service.totalSetelahEditTergesa(cart, "BIRTHDAY")) + "  <- ini berhasil");
        System.out.println();
        System.out.println("  Fitur baru jalan, fitur lama diam-diam rusak.");
        System.out.printf("  Pelanggan member kehilangan diskon %s per transaksi.%n",
                Rupiah.of(sesudah - sebelum));
    }

    private static void versi3() {
        section("VERSI 3 - Strategy (slide 13)");
        System.out.println("""
                  CheckoutService ---has---> «interface» DiscountStrategy
                  -discount: DiscountStrategy            +apply(subtotal): double
                  +total(cart): double                            ^
                                                   ...implements..|..........
                                                   |          |            |
                                          MemberDiscount  FlashSale   NewUserDiscount
                """);
        Cart cart = keranjang();
        DiscountStrategy[] rules = {
                new NoDiscount(), new MemberDiscount(), new FlashSaleDiscount(), new NewUserDiscount()
        };
        for (DiscountStrategy rule : rules) {
            v3.CheckoutService service = new v3.CheckoutService(rule);
            System.out.printf("    %-22s total = %s%n", rule.name(), Rupiah.of(service.total(cart)));
        }
        System.out.println();
        System.out.println("  CheckoutService tidak tahu nama satu pun class diskon.");
        System.out.println("  Ia hanya tahu: ada apply(), hasilnya double.");
    }

    private static void diskonBaru() {
        section("UJI KLAIM - diskon baru = satu class baru, nol edit");
        Cart cart = keranjang();
        DiscountStrategy birthday = new BirthdayDiscount();
        System.out.println("  File yang ditambah : src/v3/BirthdayDiscount.java");
        System.out.println("  File yang diubah   : (tidak ada)");
        System.out.printf("    %-22s total = %s%n", birthday.name(),
                Rupiah.of(new v3.CheckoutService(birthday).total(cart)));
        System.out.println();
        System.out.println("  Bandingkan dengan v2: method total() harus dibedah,");
        System.out.println("  dan di situlah salah ketik \"MEMBR\" tadi lahir.");
    }

    private static void tesTerpisah() {
        section("UJI KLAIM - tiap aturan bisa diuji sendiri");
        System.out.println("  Tanpa Cart, tanpa CheckoutService, cukup satu angka masuk-keluar:");
        MiniTest.assertClose("MemberDiscount(100.000)", 90_000, new MemberDiscount().apply(100_000));
        MiniTest.assertClose("FlashSaleDiscount(100.000)", 80_000, new FlashSaleDiscount().apply(100_000));
        MiniTest.assertClose("NewUserDiscount(100.000)", 95_000, new NewUserDiscount().apply(100_000));
        MiniTest.assertClose("NewUserDiscount(3.000) tidak minus", 0, new NewUserDiscount().apply(3_000));
        MiniTest.assertClose("BirthdayDiscount(100.000)", 85_000, new BirthdayDiscount().apply(100_000));
        MiniTest.summary();
        System.out.println();
        System.out.println("  Di v2, lima pengujian ini harus lewat satu method yang sama,");
        System.out.println("  dan harus selalu menyiapkan Cart lebih dulu.");
    }

    private static void tabelPerbandingan() {
        section("KENAPA KITA BUTUH PATTERN (slide 14)");
        row("", "Tanpa pattern (if/else)", "Dengan Strategy");
        row("Tambah diskon baru", "edit total(), method bersama", "tambah satu class");
        row("Risiko ke diskon lama", "tiap edit bisa merusak", "tidak ada, tidak disentuh");
        row("Testing", "hanya lewat method utuh", "tiap class sendiri-sendiri");
        row("Membaca", "satu rantai if/else panjang", "class kecil, nama jelas");
        row("Obrolan tim", "\"method gede di checkout\"", "\"itu Strategy\"");
        System.out.println();
        System.out.println("  Pattern mengubah perubahan berisiko menjadi penambahan yang aman.");
    }

    private static void row(String a, String b, String c) {
        System.out.printf("  %-22s | %-30s | %s%n", a, b, c);
    }

    private static void abstraction() {
        section("ABSTRACTION: HARGA DAN KEKUATANNYA (slide 19)");
        System.out.println("""
                  TANPA abstraction                    DENGAN abstraction
                  pemanggil tahu semua class           pemanggil hanya tahu interface

                   CheckoutService                     CheckoutService
                    |     |      |                            |
                    v     v      v                            v
                  Member Flash NewUser                «interface» DiscountStrategy
                                                               ^
                                                      Member / Flash / NewUser

                  3 ketergantungan                    1 ketergantungan
                """);
        System.out.println("  Kekuatan pattern berasal dari abstraction,");
        System.out.println("  dan itu juga harganya: tiap lapisan harus dibaca, diuji, dirawat.");
        System.out.println("  Lanjut ke project 04 untuk melihat kapan harganya tidak sepadan.");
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
