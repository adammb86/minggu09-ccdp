# Kunci Jawaban 01 — Notasi class diagram

> Untuk dosen dan untuk pemeriksaan mandiri **setelah** latihan dikerjakan.
> Pada Latihan 3 yang dinilai adalah alasan, bukan kemiripan dengan kunci ini.

## Latihan 1: tentukan panahnya

| No | Kode | Panah | Arah | Kenapa |
| --- | --- | --- | --- | --- |
| 1 | `class Invoice { private Cart cart; }` | **Association** (garis tegas) | `Invoice ──> Cart` | `Cart` disimpan sebagai field, hidup selama `Invoice` hidup (has-a) |
| 2 | `void print(Invoice inv)` di `Printer` | **Dependency** (putus-putus) | `Printer ⇢ Invoice` | `Invoice` hanya parameter, tidak disimpan (uses) |
| 3 | `class PdfInvoice extends Invoice` | **Inheritance** (tegas + segitiga kosong) | `PdfInvoice ──▷ Invoice` | `extends` (is-a) |
| 4 | `class Coupon implements DiscountStrategy` | **Realization** (putus-putus + segitiga kosong) | `Coupon ⇠⇠▷ DiscountStrategy` | `implements` sebuah kontrak |
| 5 | `void checkout() { new EmailNotification().send("ok"); }` | **Dependency** (putus-putus) | `(class pemanggil) ⇢ EmailNotification` | objek dibuat lalu langsung dibuang, tidak pernah disimpan sebagai field |

**Jebakan nomor 5.** Banyak yang menjawab association karena ada kata `new`.
Pembedanya bukan `new`, melainkan **apakah objeknya disimpan**:

```java
class A { private B b = new B(); }   // association: disimpan
class A { void f() { new B().g(); } } // dependency: dipakai sesaat lalu hilang
```

## Latihan 2: tambahkan `Coupon`

Isi `src/shop/Coupon.java`:

```java
package shop;

public class Coupon implements DiscountStrategy {

    private final String code;
    private final double amount;

    public Coupon(String code, double amount) {
        this.code = code;
        this.amount = amount;
    }

    @Override
    public double apply(double subtotal) {
        return Math.max(0, subtotal - amount);
    }

    @Override
    public String label() {
        return "Kupon " + code + " -" + Rupiah.of(amount);
    }
}
```

Demo di `Main` (satu baris, hanya untuk memperlihatkan hasilnya):

```java
new CheckoutService(new Coupon("HEMAT50", 50_000), new EmailNotification()).total(cart);
```

Jawaban pertanyaannya:

1. **Realization** — garis putus-putus dengan segitiga kosong, dari `Coupon` ke
   `«interface» DiscountStrategy`.
2. **Nol file lama diubah.** `CheckoutService`, `DiscountStrategy`, `MemberDiscount`,
   dan `FlashDiscount` tidak disentuh. Satu-satunya file lain yang berubah adalah `Main`,
   dan itu pun hanya untuk mendemokan, bukan karena dipaksa oleh desain.
3. Potongan diagram yang berubah:

   ```
           «interface» DiscountStrategy
                       ^
        ...............|...............
        |              |              |
   MemberDiscount  FlashDiscount   Coupon      <- kotak baru, satu panah baru
   ```

**Poin penting untuk dibahas:** `Math.max(0, ...)` pada `apply()` adalah keputusan
desain, bukan hiasan. Tanpa itu kupon Rp50.000 pada subtotal Rp30.000 menghasilkan
total negatif. Tanyakan ke mahasiswa: aturan "total tidak boleh negatif" itu milik
siapa — `Coupon`, atau `CheckoutService`? (Jawaban yang baik: jika berlaku untuk semua
diskon, tempatnya di `CheckoutService`; kalau hanya kupon, di `Coupon`.)

## Latihan 3: lima langkah untuk kebutuhan pembatalan

Kebutuhan: *"Kasir dapat membatalkan transaksi. Pembatalan mencatat alasan,
mengembalikan stok, dan mengirim notifikasi ke pembeli."*

| Langkah | Hasil yang diharapkan |
| --- | --- |
| 1. Cari kata benda | kasir, **transaksi (Order)**, **pembatalan (Cancellation)**, **alasan (Reason)**, **stok (Stock)**, notifikasi (sudah ada: `Notification`), pembeli (`Customer`) |
| 2. Tambah data & aksi | `Cancellation`: `-reason`, `-cancelledAt`, `-order`; `CancellationService`: `+cancel(order, reason)`; `Stock`: `+restore(order)` |
| 3. Cari yang berubah-ubah | **cara memberi tahu pembeli** (sudah ada abstraksinya: `Notification`). Alasan pembatalan hanya data, bukan perilaku — jangan dibuat hierarki class |
| 4. Sambungkan | `CancellationService ──has──> Notification`, `CancellationService ──has──> Stock`, `CancellationService ⇢ Order` (parameter), `Cancellation ──> Order` |
| 5. Stress-test | lihat di bawah |

Bentuk diagramnya:

```
CancellationService ⇢ Order
 -notifier: Notification
 -stock: Stock
 +cancel(order: Order, reason: String)
        |            |
        v            v
   Notification    Stock
```

**Langkah 5 — uji dengan kebutuhan baru:** *"pembatalan oleh admin tidak mengirim
notifikasi."*

Jawaban yang benar bukan satu, tetapi harus menunjukkan proses berpikirnya:

- **Jawaban naif:** tambahkan `if (role.equals("ADMIN")) { ... }` di dalam `cancel()`.
  Diagram tidak berubah, tetapi masalahnya persis sama dengan `total()` di project 02:
  satu method mulai memutuskan perilaku. Aturan berikutnya ("pembatalan sistem juga
  tidak kirim notifikasi") akan mengedit method yang sama lagi.
- **Jawaban yang lebih baik:** siapa yang diberi tahu adalah hal yang **berubah-ubah**,
  jadi ia pantas dipisah: `«interface» CancellationNotice` dengan implementasi
  `NotifyCustomer` dan `NotifyNobody`. `CancellationService` memegang satu `CancellationNotice`.
- **Jawaban yang paling jujur di minggu ini:** aturannya baru satu, jadi `if` sederhana
  masih boleh — **asal dicatat** bahwa jika aturan kedua muncul, abstraksinya diekstrak.
  Inilah YAGNI di project 04, bukan alasan untuk malas.

Nilai penuh diberikan jika mahasiswa menyebut konsekuensi tiap pilihan, bukan sekadar
memilih salah satunya.
