# 02 — Online Shop Checkout: dari if/else ke Strategy

> Slide 9–14 dan 19: *So, why do we need design patterns?*, *Four elements of a pattern*,
> *Case: Online Shop Checkout*, *Requirements change*, *Solution: Strategy*,
> *Why we needed a pattern*, *What is an abstraction?*

Ini project inti sesi. Tiga versi kode hidup berdampingan supaya bisa dibandingkan
langsung di terminal.

## Cara menjalankan

**IntelliJ IDEA:** buka folder `02-checkout-strategy`, jalankan `week02.Main`.
Lihat [BUKA_DI_INTELLIJ.md](../BUKA_DI_INTELLIJ.md) untuk langkah detail.

**Terminal:**

```sh
./run.sh
```

## Tiga versi

| Paket | Isi | Status |
| --- | --- | --- |
| `src/v1` | `total(cart)` tanpa diskon | Benar. Tidak perlu pattern |
| `src/v2` | `total(cart, type)` dengan rantai if/else | Mulai sulit diubah |
| `src/v3` | `DiscountStrategy` + satu class per aturan | Perubahan jadi penambahan |

## Dua bukti yang dijalankan program

1. **Satu huruf merusak diskon lama.** `v2.CheckoutService.totalSetelahEditTergesa()`
   adalah hasil edit tergesa-gesa saat menambah diskon ulang tahun: `"MEMBER"` tanpa sengaja
   menjadi `"MEMBR"`. Tidak ada error compile, tidak ada exception — diskon member hanya
   berhenti bekerja. Fitur baru jalan, fitur lama diam-diam rusak.
2. **Diskon baru = satu class baru, nol edit.** `src/v3/BirthdayDiscount.java` ditambahkan
   terakhir. Tidak ada satu baris pun di `CheckoutService`, `DiscountStrategy`, atau diskon
   lain yang ikut berubah.

Ditambah pembuktian "each rule can be tested alone": tiap strategy diuji dengan satu
angka masuk–keluar, tanpa menyiapkan `Cart` maupun `CheckoutService`.

## Urutan berpikir (bukan urutan menghafal)

```
masalah                    keluarga        pattern
satu method memutuskan  -> Behavioral  ->  Strategy
cara menghitung harga
```

Nama pattern datang **terakhir**. Kalau dimulai dari nama, yang terjadi adalah
project 04 (abstraksi tanpa masalah).

## Empat elemen pattern pada kasus ini (slide 10)

| Elemen | Isi untuk Strategy |
| --- | --- |
| Name | Strategy |
| Problem | Satu method memilih perilaku lewat rantai if/else yang terus bertambah |
| Solution | Tiap aturan menjadi class sendiri di balik satu interface |
| Consequence | (+) aturan baru = 1 class baru  (−) lebih banyak class untuk dibaca & dirawat |

## Diagram versi 3

```
 CheckoutService ---has---> «interface» DiscountStrategy
 -discount: DiscountStrategy            +apply(subtotal): double
 +total(cart): double                            ^
                                  ...implements..|...........
                                  |         |         |     |
                          MemberDiscount  Flash   NewUser  Birthday
```

## Latihan

- Soal: [`exercise/EXERCISE.md`](exercise/EXERCISE.md)
- Kunci: [`exercise/KUNCI_JAWABAN.md`](exercise/KUNCI_JAWABAN.md) — buka **setelah** mengerjakan

## Checkpoint sebelum lanjut ke project 03

1. Sebutkan tiga alasan kenapa `total()` versi 2 sulit diubah.
2. Kenapa bug `"MEMBR"` tidak tertangkap compiler maupun test lama?
3. Lengkapi urutannya: masalah → ? → nama pattern.
4. Sebutkan satu *kerugian* Strategy (bukan keuntungannya).
