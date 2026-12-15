package week03;

import behavioral.CheckoutServiceAfter;
import behavioral.CheckoutServiceBefore;
import behavioral.LoyaltyListener;
import behavioral.RecommendationListener;
import behavioral.StatisticListener;
import behavioral.StockListener;
import creational.OrderServiceAfter;
import creational.OrderServiceBefore;
import creational.SenderFactory;
import structural.LabelPrinter;
import structural.OtherVendorLabelAdapter;
import structural.ShippingServiceAfter;
import structural.ShippingServiceBefore;
import structural.VendorLabelAdapter;

/**
 * Project 03 - Tiga keluarga pattern (slide 15-18).
 *
 * Semua contoh memakai domain yang sama (toko online) supaya perbandingannya adil.
 * Nama pattern resmi sengaja tidak disebut: sesuai catatan slide, yang dibahas
 * minggu ini adalah KELUARGA-nya, bukan nama patternnya.
 */
public class Main {

    public static void main(String[] args) {
        header("PROJECT 03 - CREATIONAL, STRUCTURAL, BEHAVIORAL");

        pertanyaanPembeda();
        creational();
        structural();
        behavioral();
        ringkasan();
    }

    private static void pertanyaanPembeda() {
        section("CARA MEMBEDAKAN (slide 15)");
        System.out.println("  Tanyakan: APA YANG SULIT DIUBAH?");
        System.out.println();
        System.out.printf("  %-12s %-34s %s%n", "KELUARGA", "PERTANYAAN", "SINYAL DI KODE");
        System.out.printf("  %-12s %-34s %s%n", "Creational", "Siapa yang membuat objek, dan bagaimana?",
                "banyak if/else di sekitar new");
        System.out.printf("  %-12s %-34s %s%n", "Structural", "Bagaimana class disusun bersama?",
                "class yang tidak saling cocok");
        System.out.printf("  %-12s %-34s %s%n", "Behavioral", "Bagaimana objek berbicara & berbagi tugas?",
                "satu class memanggil banyak class");
    }

    private static void creational() {
        section("KELUARGA 1: CREATIONAL (slide 16)");
        kartu("Ask", "Siapa yang membuat objek, dan bagaimana?");
        kartu("Components", "Client, Creator, Product, Concrete product");
        kartu("Benefit", "pemanggil tidak terikat class konkret; aturan pembuatan objek di satu tempat");
        kartu("Cost", "lebih banyak class; asal objek jadi lebih sulit dilacak");
        kartu("Consequence", "kode berhenti memakai new langsung, ia meminta kepada creator");

        System.out.println();
        System.out.println("  MASALAH - pemilihan kanal disalin di dua method:");
        OrderServiceBefore before = new OrderServiceBefore();
        before.confirm("budi@mail.com", "email");
        before.cancel("0812xxxx", "whatsapp");
        System.out.println();
        System.out.println("    Kanal baru 'telegram' ditambahkan, tetapi hanya di satu tempat...");
        before.confirm("@budi", "telegram");
        System.out.println("      (tidak ada yang terkirim, tidak ada error juga)");
        before.cancel("@budi", "telegram");
        System.out.println("      (diam juga)");

        System.out.println();
        System.out.println("  SOLUSI - satu Creator: SenderFactory");
        System.out.println("    Client   : OrderServiceAfter");
        System.out.println("    Creator  : SenderFactory");
        System.out.println("    Product  : «interface» Sender");
        System.out.println("    Concrete : EmailSender, WhatsappSender, TelegramSender");
        System.out.println();
        OrderServiceAfter after = new OrderServiceAfter(new SenderFactory());
        after.confirm("budi@mail.com", "email");
        after.cancel("0812xxxx", "whatsapp");
        after.confirm("@budi", "telegram");
        after.cancel("@budi", "telegram");
        System.out.println();
        System.out.println("    Kanal terdaftar di satu tempat, jadi kedua method ikut benar sekaligus.");
        System.out.println("    Catatan: switch di factory hanya MEMILIH OBJEK, bukan berisi logika bisnis.");
    }

    private static void structural() {
        section("KELUARGA 2: STRUCTURAL (slide 17)");
        kartu("Ask", "Bagaimana class disusun bersama?");
        kartu("Components", "Client, Wrapper, Original classes, Interface");
        kartu("Benefit", "memakai kode lama/pihak ketiga tanpa mengeditnya");
        kartu("Cost", "satu class tambahan; tiap panggilan lewat satu lompatan ekstra");
        kartu("Consequence", "kode asli tetap, tetapi wrapper kini jadi tanggung jawab kita");

        System.out.println();
        System.out.println("  MASALAH - detail vendor bocor ke logika pengiriman kita:");
        System.out.println("""
                      LabelRequest request = new LabelRequest();
                      request.setKodeItem(itemCode);
                      request.setAlamat(address);
                      new VendorLabelClient().printLabel(request);
                """);
        new ShippingServiceBefore().ship("BK-001", "Bandung");

        System.out.println();
        System.out.println("  SOLUSI - wrapper di antara client dan kode asli:");
        System.out.println("    ShippingServiceAfter ---> «interface» LabelPrinter");
        System.out.println("                                      ^");
        System.out.println("                     VendorLabelAdapter   OtherVendorLabelAdapter");
        System.out.println("                              |                    |");
        System.out.println("                     VendorLabelClient    OtherVendorLabelClient  (tidak diedit)");
        System.out.println();
        LabelPrinter vendorA = new VendorLabelAdapter();
        new ShippingServiceAfter(vendorA).ship("BK-001", "Bandung");

        System.out.println();
        System.out.println("    Vendor diganti ke vendor B (API-nya beda total):");
        LabelPrinter vendorB = new OtherVendorLabelAdapter();
        new ShippingServiceAfter(vendorB).ship("BK-001", "Bandung");
        System.out.println();
        System.out.println("    File yang berubah saat ganti vendor: adapter saja.");
        System.out.println("    ShippingServiceAfter tidak disentuh sama sekali.");
    }

    private static void behavioral() {
        section("KELUARGA 3: BEHAVIORAL (slide 18)");
        kartu("Ask", "Bagaimana objek berbicara dan berbagi tugas?");
        kartu("Components", "Context, Interface, Concrete behaviors, Messages");
        kartu("Benefit", "satu aturan berubah di satu tempat; perilaku bisa ditambah & diuji satuan");
        kartu("Cost", "banyak class kecil; alur tersebar sehingga bug lebih lama dicari");
        kartu("Consequence", "kerja pindah dari satu method besar ke beberapa objek yang bekerja sama");

        System.out.println();
        System.out.println("  MASALAH - satu method memanggil semuanya secara berurutan:");
        new CheckoutServiceBefore().checkout("ORD-77");
        System.out.println("      (mau mematikan statistik saat testing? tidak bisa)");

        System.out.println();
        System.out.println("  SOLUSI - context + daftar perilaku:");
        CheckoutServiceAfter service = new CheckoutServiceAfter()
                .register(new StockListener())
                .register(new StatisticListener())
                .register(new RecommendationListener());
        System.out.println("    terdaftar: " + service.registered());
        service.checkout("ORD-78");

        System.out.println();
        System.out.println("    Tambah perilaku baru = satu class baru (LoyaltyListener):");
        service.register(new LoyaltyListener());
        System.out.println("    terdaftar: " + service.registered());
        service.checkout("ORD-79");

        System.out.println();
        System.out.println("    Susunan untuk unit test: cukup stok saja.");
        CheckoutServiceAfter forTest = new CheckoutServiceAfter().register(new StockListener());
        forTest.checkout("ORD-TEST");
    }

    private static void ringkasan() {
        section("RINGKASAN");
        System.out.printf("  %-12s %-30s %s%n", "KELUARGA", "MASALAH DI PROJECT INI", "YANG DITAMBAHKAN");
        System.out.printf("  %-12s %-30s %s%n", "Creational", "new tersebar di dua method", "SenderFactory");
        System.out.printf("  %-12s %-30s %s%n", "Structural", "API vendor tidak cocok", "LabelPrinter + adapter");
        System.out.printf("  %-12s %-30s %s%n", "Behavioral", "satu method memanggil semua", "CheckoutListener");
        System.out.println();
        System.out.println("  Ketiganya menambah class. Itu harganya.");
        System.out.println("  Yang membedakan layak atau tidak: apakah masalahnya sudah benar-benar ada.");
    }

    private static void kartu(String judul, String isi) {
        System.out.printf("  %-14s: %s%n", judul, isi);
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
