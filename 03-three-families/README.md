# 03 — Tiga keluarga pattern

> Slide 15–18: *When is it Creational, Structural or Behavioral?* dan kartu tiap keluarga.

Semua contoh memakai domain yang sama (toko online) supaya perbandingan antar keluarga adil.
Nama pattern resmi (Factory Method, Adapter, Observer) **sengaja tidak dipakai** — sesuai
catatan slide 16–18: minggu ini yang dibahas keluarganya, nama patternnya minggu depan.

## Cara menjalankan

**IntelliJ IDEA:** buka folder `03-three-families`, jalankan `week03.Main`.
Lihat [BUKA_DI_INTELLIJ.md](../BUKA_DI_INTELLIJ.md) untuk langkah detail.

**Terminal:**

```sh
./run.sh
```

## Pertanyaan pembeda

| Keluarga | Pertanyaan | Sinyal di kode |
| --- | --- | --- |
| Creational | Siapa yang membuat objek, dan bagaimana? | banyak `if/else` di sekitar `new` |
| Structural | Bagaimana class disusun bersama? | class yang tidak saling cocok |
| Behavioral | Bagaimana objek berbicara & berbagi tugas? | satu class memanggil banyak class |

## Isi tiap paket

### `src/creational` — siapa yang membuat objek

Masalah: pemilihan kanal notifikasi disalin di `confirm()` **dan** `cancel()`.
Program memperlihatkan bug nyatanya: kanal `telegram` didaftarkan hanya di satu method,
sehingga method lainnya diam tanpa error.

```
OrderServiceAfter ---> SenderFactory ---creates---> «interface» Sender
   (client)              (creator)                      (product)
                                                            ^
                              EmailSender / WhatsappSender / TelegramSender
```

### `src/structural` — bagaimana class disambungkan

Masalah: `VendorLabelClient` milik pihak ketiga punya API yang tidak kita sukai
(`printLabel(LabelRequest)` dengan setter), dan tidak boleh diedit.

```
ShippingServiceAfter ---> «interface» LabelPrinter
                                 ^
            VendorLabelAdapter        OtherVendorLabelAdapter
                   |                            |
            VendorLabelClient         OtherVendorLabelClient    (tidak diedit)
```

Program mengganti vendor A → vendor B. Yang berubah hanya adapter;
`ShippingServiceAfter` tidak disentuh.

### `src/behavioral` — bagaimana objek berbagi tugas

Masalah: `checkout()` memanggil stok, statistik, dan rekomendasi secara berurutan.
Setelah diperbaiki, perilaku bisa didaftarkan, ditambah (`LoyaltyListener`),
dan dikurangi saat unit test.

## Catatan penting tentang `switch` di factory

`SenderFactory` masih berisi `switch`. Itu **tidak sama** dengan `if/else` di
`CheckoutService` versi 2 (project 02):

| | `if/else` di `total()` | `switch` di `SenderFactory` |
| --- | --- | --- |
| Isinya | logika bisnis perhitungan harga | pemilihan objek |
| Jumlah tempat | tersebar mengikuti fitur | satu tempat |
| Saat berubah | aturan lama ikut berisiko | hanya daftar kanal bertambah |

## Latihan

- Soal: [`exercise/EXERCISE.md`](exercise/EXERCISE.md)
- Kunci: [`exercise/KUNCI_JAWABAN.md`](exercise/KUNCI_JAWABAN.md) — buka **setelah** mengerjakan

## Checkpoint sebelum lanjut ke project 04

1. Satu pertanyaan apa yang dipakai untuk menentukan keluarga pattern?
2. Diberi kode yang memanggil API pihak ketiga dengan payload aneh — keluarga mana?
3. Kenapa `switch` di `SenderFactory` tidak dianggap masalah yang sama dengan `if/else` di
   `total()` versi 2?
