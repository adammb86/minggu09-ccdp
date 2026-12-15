package week01;

import shop.Cart;
import shop.CheckoutService;
import shop.DiscountStrategy;
import shop.EmailNotification;
import shop.FlashDiscount;
import shop.Item;
import shop.MemberDiscount;
import shop.Notification;
import shop.PremiumCart;
import shop.Rupiah;
import shop.SmsNotification;

/**
 * Project 01 - Dari class diagram ke code (slide 3-8).
 *
 * Program ini membaca diagram utuh slide 7 baris demi baris, lalu memperlihatkan
 * potongan kode yang menghasilkan tiap panah, dan terakhir menjalankan kodenya.
 */
public class Main {

    public static void main(String[] args) {
        header("PROJECT 01 - DARI CLASS DIAGRAM KE CODE");

        diagram();
        kotak();
        panah();
        jalankan();
        limaLangkah();

        System.out.println();
        System.out.println("Kesimpulan: tidak ada panah yang muncul dari udara.");
        System.out.println("Setiap panah punya satu baris kode penyebabnya.");
    }

    private static void diagram() {
        section("1. Diagram utuh (slide 7)");
        System.out.println("""
                                      (2) dependency, putus-putus
                   CheckoutService  - - - - - - - - - ->  Cart  ---has 1..*--->  Item
                   -discount: DiscountStrategy             -items: List<Item>    -price: double
                   -notifier: Notification                 +subtotal(): double   +getPrice(): double
                   +total(cart: Cart): double                      ^             #validate(): void
                        |        |                                 |
                   (1)  |        | (1) association, tegas       (3)| inheritance
                        v        v                                 |
                «interface»    «abstract»                     PremiumCart
                DiscountStrategy  Notification
                +apply(sub)       +send(m)
                      ^           +deliver(text)
                   (4)|                ^
                      |            (3) |
             MemberDiscount        EmailNotification
             FlashDiscount         SmsNotification

                (1) association  : garis tegas            -> disimpan sebagai field   (has-a)
                (2) dependency   : garis putus-putus      -> hanya dipakai sesaat     (uses)
                (3) inheritance  : tegas + segitiga       -> extends                  (is-a)
                (4) realization  : putus-putus + segitiga -> implements interface     (contract)
                """);
    }

    private static void kotak() {
        section("2. Zoom in: isi kotak (slide 5)");
        System.out.println("  Item punya tiga visibility sekaligus:");
        System.out.println("    -price: double        private   -> hanya di dalam Item");
        System.out.println("    +getPrice(): double   public    -> class lain boleh memanggil");
        System.out.println("    #validate(): void     protected -> Item dan turunannya");
        System.out.println();
        System.out.println("  Dua kotak khusus:");
        System.out.println("    «interface» DiscountStrategy  -> hanya tanda tangan method");
        System.out.println("    «abstract»  Notification      -> send() sudah berisi kode,");
        System.out.println("                                     deliver() wajib diisi subclass");
    }

    private static void panah() {
        section("3. Empat panah dan baris kode penyebabnya (slide 6)");
        baris("association", "Cart --has 1..*--> Item",
                "private final List<Item> items = new ArrayList<>();");
        baris("dependency", "CheckoutService - - -> Cart",
                "public double total(Cart cart) { ... }   // Cart cuma parameter");
        baris("inheritance", "PremiumCart --|> Cart",
                "public class PremiumCart extends Cart { ... }");
        baris("realization", "MemberDiscount ..|> DiscountStrategy",
                "public class MemberDiscount implements DiscountStrategy { ... }");
    }

    private static void baris(String relasi, String panah, String kode) {
        System.out.printf("  %-12s %-42s%n", relasi.toUpperCase(), panah);
        System.out.println("               kode: " + kode);
    }

    private static void jalankan() {
        section("4. Diagram yang sama, dijalankan");

        Cart cart = new Cart()
                .add(new Item("Kaos polos", 85_000))
                .add(new Item("Topi", 65_500))
                .add(new Item("Totebag", 49_900));

        System.out.println("  Isi keranjang (association 1..*):");
        cart.getItems().forEach(item ->
                System.out.printf("    - %-12s %s%n", item.getName(), Rupiah.of(item.getPrice())));
        System.out.println("    subtotal() = " + Rupiah.of(cart.subtotal()));

        System.out.println();
        System.out.println("  CheckoutService + MemberDiscount + EmailNotification:");
        DiscountStrategy member = new MemberDiscount();
        Notification email = new EmailNotification();
        double total = new CheckoutService(member, email).total(cart);
        System.out.println("    " + member.label() + " -> total " + Rupiah.of(total));

        System.out.println();
        System.out.println("  Tukar isi field saja, class CheckoutService tidak diubah:");
        DiscountStrategy flash = new FlashDiscount();
        Notification sms = new SmsNotification();
        double total2 = new CheckoutService(flash, sms).total(cart);
        System.out.println("    " + flash.label() + " -> total " + Rupiah.of(total2));

        System.out.println();
        System.out.println("  Inheritance: PremiumCart mengganti perilaku subtotal()");
        Cart premium = new PremiumCart()
                .add(new Item("Kaos polos", 85_000))
                .add(new Item("Topi", 65_500))
                .add(new Item("Totebag", 49_900));
        System.out.println("    Cart.subtotal()        = " + Rupiah.of(cart.subtotal()));
        System.out.println("    PremiumCart.subtotal() = " + Rupiah.of(premium.subtotal())
                + "   (dibulatkan ke bawah per 1000)");
    }

    private static void limaLangkah() {
        section("5. Lima langkah membuat diagram ini (slide 8)");
        langkah(1, "Cari kata benda", "Cart, Item, CheckoutService, Discount, Notification");
        langkah(2, "Tambah data & aksi", "Cart: items + subtotal()");
        langkah(3, "Cari yang berubah-ubah", "aturan diskon -> «interface» DiscountStrategy");
        langkah(4, "Sambungkan", "MemberDiscount implements DiscountStrategy");
        langkah(5, "Uji dengan kebutuhan baru", "tambah NewUserDiscount: 1 class baru, 0 edit");
    }

    private static void langkah(int no, String judul, String contoh) {
        System.out.printf("  %d. %-26s contoh: %s%n", no, judul, contoh);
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
