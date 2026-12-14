# Latihan 01 — Notasi class diagram

## Latihan 1: tentukan panahnya

Untuk tiap potongan kode, tentukan jenis panah (association / dependency / inheritance /
realization) dan arahnya.

| No | Kode | Panah | Arah |
| --- | --- | --- | --- |
| 1 | `class Invoice { private Cart cart; }` | | |
| 2 | `void print(Invoice inv) { ... }` di class `Printer` | | |
| 3 | `class PdfInvoice extends Invoice { ... }` | | |
| 4 | `class Coupon implements DiscountStrategy { ... }` | | |
| 5 | `void checkout() { new EmailNotification().send("ok"); }` | | |

> Petunjuk nomor 5: objek dibuat lalu langsung dibuang. Panahnya yang mana?

## Latihan 2: tambahkan `Coupon`

Buat class `Coupon` di `src/shop/` dengan ketentuan:

- menyimpan `code` (String) dan `amount` (double) sebagai atribut private,
- memotong subtotal sebesar `amount`,
- bisa dipakai `CheckoutService` **tanpa mengubah satu baris pun** di `CheckoutService.java`.

Setelah selesai, jawab:

1. Panah apa yang muncul antara `Coupon` dan `DiscountStrategy`?
2. Berapa file lama yang harus Anda ubah? (jawaban yang benar: 0, kecuali `Main` untuk demo)
3. Gambar ulang potongan diagram yang berubah.

## Latihan 3: lima langkah (slide 8)

Kebutuhan baru:

> "Kasir dapat membatalkan transaksi. Pembatalan mencatat alasan, mengembalikan stok,
> dan mengirim notifikasi ke pembeli."

Kerjakan lima langkah berurutan dan tulis hasilnya:

| Langkah | Hasil |
| --- | --- |
| 1. Cari kata benda | |
| 2. Tambah data & aksi | |
| 3. Cari yang berubah-ubah | |
| 4. Sambungkan (pilih panahnya) | |
| 5. Stress-test: tambah satu kebutuhan lagi | |

Langkah 5 memakai kebutuhan uji: *"pembatalan oleh admin tidak mengirim notifikasi"*.
Jika beberapa class harus berubah, gambar ulang diagramnya.
