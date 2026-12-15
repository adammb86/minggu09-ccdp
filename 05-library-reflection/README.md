# 05 — Self Reflection: sistem perpustakaan

> Slide 25–29: *Self Reflection*, *Case 1: Problems before patterns*,
> *Case 2: Telegram channel*, *Case 3: appropriate or excessive?*,
> *Case 4: working is not the same as needed*.

Project ini **bukan kunci jawaban**. Ia menyiapkan bahan: kode bermasalah yang bisa
dijalankan, bukti bug kanal Telegram, dan satu kemungkinan versi perbaikan untuk
dibandingkan dengan jawaban Anda sendiri.

Karena mengikuti soal tugas, identifier di project ini memakai Bahasa Indonesia
(`pinjam`, `Anggota`, `Buku`) — berbeda dengan project 01–04.

## Cara menjalankan

**IntelliJ IDEA:** buka folder `05-library-reflection`, jalankan `week05.Main`.
Lihat [BUKA_DI_INTELLIJ.md](../BUKA_DI_INTELLIJ.md) untuk langkah detail.

**Terminal:**

```sh
./run.sh
```

## `src/before` — kode pada slide 25

Tiga bagian yang membuat perubahan sulit sudah ditandai komentar di
`before/LayananPeminjaman.java`:

| Tanda | Potongan kode | Akar masalah | Keluarga |
| --- | --- | --- | --- |
| `MASALAH 1` | blok `if` kanal + `new EmailSender()`, disalin ke `kembalikan()` | satu kebutuhan tersebar di dua tempat | Creational |
| `MASALAH 2` | `LabelRequest` + `VendorLabelClient` dipanggil langsung | detail pihak ketiga bocor ke logika kita | Structural |
| `MASALAH 3` | `stok`, `statistik`, `rekomendasi` dipanggil berurutan | satu method memegang semua efek samping | Behavioral |

## Bug Case 2 yang benar-benar terjadi

Kanal `telegram` sengaja ditambahkan **hanya di `pinjam()`**. Saat program dijalankan:

- `pinjam(..., "telegram")` → notifikasi terkirim,
- `kembalikan(..., "telegram")` → **tidak ada notifikasi sama sekali**, tanpa error,
  tanpa exception, dan test lama tetap hijau.

Inilah bentuk konkret dari pelanggaran prinsip *satu perubahan kebutuhan = satu tempat*.

## `src/after` — satu kemungkinan perbaikan

```
LayananPeminjaman ---> PengirimFactory ---creates---> «interface» Pengirim
                                                              ^
                               PengirimEmail / PengirimWhatsapp / PengirimTelegram

                  ---> «interface» PencetakLabel <|.. PencetakLabelVendor -> VendorLabelClient
                                                 <|.. PencetakLabelPalsu  (untuk test)

                  ---> «interface» PeristiwaPeminjaman <|.. PendengarStok
                                                       <|.. PendengarStatistik
                                                       <|.. PendengarRekomendasi
```

Setelah perbaikan, menambah Telegram = **1 file baru + 1 baris di factory**, dan
`pinjam()` maupun `kembalikan()` ikut benar sekaligus.

## Yang sengaja TIDAK diubah

`perpustakaan.Denda` tetap satu method biasa. Hanya ada satu aturan denda dan tidak ada
rencana berubah (Case 3 nomor 3), jadi membungkusnya dengan interface justru masuk ke
jebakan project 04. **Tidak semua bagian kode harus menjadi pattern.**

## Latihan

- Soal: [`exercise/EXERCISE.md`](exercise/EXERCISE.md) — keempat task tugas dengan tabel siap diisi
- Kunci & rubrik: [`exercise/KUNCI_JAWABAN.md`](exercise/KUNCI_JAWABAN.md) —
  **pegangan dosen**, sebaiknya tidak dibagikan sebelum batas pengumpulan

## Urutan mengerjakan yang disarankan

1. Baca `src/before/LayananPeminjaman.java`, jalankan `./run.sh`, berhenti di bagian
   "CASE 2".
2. Kerjakan Case 1 dan Case 2 **sebelum** membaca `src/after/`.
3. Kerjakan Case 3 dengan empat pertanyaan slide 23, baru bandingkan dengan project 06.
4. Kerjakan Case 4, lalu baru baca `src/after/` sebagai pembanding.
