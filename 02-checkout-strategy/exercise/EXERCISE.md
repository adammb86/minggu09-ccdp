# Latihan 02 — Strategy

## Latihan 1: diskon pelajar di dua versi

Marketing minta diskon baru: **pelajar, potong 12%, maksimal potongan Rp20.000.**

Kerjakan dua kali:

1. Di `src/v2/CheckoutService.java` — tambahkan cabang `"STUDENT"`.
2. Di `src/v3/` — tambahkan `StudentDiscount.java`.

Lalu isi tabel ini (hitung sendiri dari pekerjaan Anda, bukan dari slide):

| | v2 (if/else) | v3 (Strategy) |
| --- | --- | --- |
| Jumlah file yang **dibuat** | | |
| Jumlah file lama yang **diubah** | | |
| Jumlah baris lama yang tersentuh | | |
| Diskon lain yang berisiko rusak | | |
| Bisakah diuji tanpa `Cart`? | | |

## Latihan 2: aturan yang butuh data tambahan

Diskon baru: **gratis ongkir Rp15.000, hanya jika subtotal di atas Rp300.000.**

Pertanyaan:

1. Apakah `apply(double subtotal)` masih cukup? Kenapa?
2. Jika butuh data lain (misal jumlah item atau wilayah), apa pilihan Anda:
   mengubah tanda tangan interface, atau mengoper objek `Cart`?
3. Apa konsekuensi tiap pilihan untuk class diskon yang sudah ada?

> Catatan: pertanyaan ini sengaja tidak punya satu jawaban benar.
> Yang dinilai adalah alasan dan konsekuensinya.

## Latihan 3: siapa yang memilih strategy?

Di `Main`, class diskon dipilih dengan `new MemberDiscount()`. Di aplikasi nyata,
pilihan itu datang dari input pengguna berupa `String`.

1. Di mana `String` → `DiscountStrategy` sebaiknya diterjemahkan?
2. Bukankah itu berarti `if/else` kembali muncul? Apa bedanya dengan v2?
3. Keluarga pattern apa yang biasanya menangani urusan "siapa yang membuat objek"?

> Petunjuk: lihat project 03, bagian Creational. Satu `if/else` untuk **memilih objek**
> berbeda sifatnya dengan `if/else` yang **berisi logika perhitungan**.

## Latihan 4: kapan v1 lebih baik dari v3?

Tulis satu skenario nyata di mana versi 1 (`return cart.subtotal()`) adalah jawaban
yang paling tepat, dan jelaskan dengan empat pertanyaan di slide 23.
