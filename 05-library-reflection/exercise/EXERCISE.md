# Latihan 05 — Tugas Self Reflection

Dikumpulkan paling lambat sebelum pertemuan 10.
Semua kasus memakai method `pinjam()` pada `src/before/LayananPeminjaman.java`.

> Kerjakan **sebelum** membaca `src/after/`. Versi after hanya satu kemungkinan jawaban;
> jawaban Anda bisa berbeda dan tetap benar selama alasannya kuat.

## Case 1 — Problems before patterns

Temukan tiga bagian kode yang membuat perubahan di masa depan sulit. Untuk tiap bagian,
jelaskan akar masalahnya, lalu tentukan keluarga pattern yang cocok.

| No | (1) Potongan kode | (2) Akar masalah | (3) Keluarga |
| --- | --- | --- | --- |
| 1 | | | |
| 2 | | | |
| 3 | | | |

Pertanyaan tambahan: apakah ada bagian keempat yang **tidak** perlu diubah? Sebutkan.

## Case 2 — Kanal Telegram

Perpustakaan memutuskan menambah kanal Telegram.

| Pertanyaan | Jawaban |
| --- | --- |
| Berapa tempat di kode yang harus berubah? | |
| Apa yang bisa salah jika hanya satu yang diperbarui? | |
| Apakah kesalahan itu akan terdeteksi oleh compiler? | |
| Apakah akan terdeteksi oleh test yang sudah ada? | |
| Hubungkan dengan prinsip "satu perubahan kebutuhan = satu tempat" | |

Setelah mengisi tabel, jalankan `./run.sh` dan bandingkan dengan bagian
"CASE 2 - PERPUSTAKAAN MENAMBAH KANAL TELEGRAM".

## Case 3 — Layak atau berlebihan?

| No | Rencana | Kondisi | Putusan (keep/skip) dan alasannya |
| --- | --- | --- | --- |
| 1 | Lapisan Creational untuk kanal notifikasi | pemilihan kanal sudah terduplikasi di dua method | |
| 2 | Wrapper Structural untuk vendor label | penggantian vendor dijadwalkan semester depan | |
| 3 | Interface untuk aturan denda | hanya satu aturan, tanpa rencana berubah | |
| 4 | Lapisan Behavioral untuk laporan harian ke banyak penerima | hanya satu penerima, tanpa rencana bertambah | |
| 5 | Interface untuk layanan email | satu implementasi, tetapi harus bisa diganti saat unit test | |

Gunakan empat pertanyaan slide 23 untuk tiap baris. Project 06 bisa dipakai
sebagai pembanding **setelah** Anda mengisi tabel ini sendiri.

Perhatian khusus: baris 3 dan 5 sama-sama "interface dengan satu implementasi",
tetapi putusannya berbeda. Jelaskan pembedanya.

## Case 4 — Bekerja bukan berarti dibutuhkan

Seorang rekan berencana memperbaiki `pinjam()` dengan prompt:

> "Apply the best design pattern to this code."

1. Jelaskan kenapa prompt ini berisiko menambah lapisan yang tidak perlu (minimal 3 alasan).
2. Tulis prompt yang lebih baik, yang menyebut: masalah nyata, perubahan yang
   diantisipasi, dan batasan.

   ```
   (tulis prompt Anda di sini)
   ```

3. Susun cara Anda mereview kode hasil AI sebelum merge, memakai jawaban Case 3.

   | Langkah | Apa yang diperiksa | Kapan ditolak |
   | --- | --- | --- |
   | 1 | | |
   | 2 | | |
   | 3 | | |

## Latihan kode (opsional, untuk nilai tambah)

1. Tambahkan kanal **SMS** pada versi `after`. Catat: berapa file dibuat, berapa diubah.
2. Tambahkan efek samping baru **"kirim laporan ke pustakawan"** sebagai
   `PeristiwaPeminjaman` baru, tanpa mengubah `after/LayananPeminjaman.java`.
3. Ganti vendor label ke vendor lain dengan API berbeda, dan buktikan hanya
   wrapper yang berubah.
4. Jangan sentuh `perpustakaan.Denda`. Jelaskan kenapa.
