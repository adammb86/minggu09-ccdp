# Latihan 04 — Biaya sebuah abstraksi

## Latihan 1: ubah tarif denda

Keuangan mengubah denda dari **1% menjadi 1,5% per hari**.

Lakukan perubahan di kedua desain, lalu catat:

| | Desain A | Desain B |
| --- | --- | --- |
| File yang dibuka untuk **mencari** tempatnya | | |
| File yang **diubah** | | |
| Waktu yang Anda butuhkan (jujur saja) | | |

Pertanyaan: untuk perubahan jenis ini, apakah abstraksi Desain B membantu sama sekali?

## Latihan 2: perubahan yang berbeda sifatnya

Sekarang kebutuhannya: **denda maksimal 20% dari nilai tagihan.**

| | Desain A | Desain B |
| --- | --- | --- |
| Di mana aturan ini ditaruh? | | |
| Apakah aturan lama berisiko rusak? | | |

Bandingkan jawaban Latihan 1 dan 2. Apa pola yang Anda lihat tentang
**jenis perubahan** yang benar-benar dibantu oleh abstraksi?

## Latihan 3: ukur sendiri

Jalankan `./run.sh` dan catat angka dari bagian 2 dan 3. Lalu jawab:

1. Berapa langkah baca Desain B? Apakah salah satunya tidak mengandung logika sama sekali?
2. Berapa baris kode tambahan yang dibayar untuk perilaku yang identik?
3. Jika satu file berisi 1 menit waktu baca, berapa menit yang hilang setiap kali
   ada orang baru mencari rumus denda?

## Latihan 4: nilai dengan empat pertanyaan

Sebuah tim mengusulkan `ReportExporter` sebagai interface, padahal hanya ada satu
implementasi: `PdfReportExporter`. Namun mereka berkata: *"nanti pasti ada Excel."*

| Pertanyaan | Jawaban Anda |
| --- | --- |
| 1 Masalah apa yang diselesaikan hari ini? | |
| 2 Perubahan mana yang jadi lebih mudah? | |
| 3 Apakah versi sederhana sudah cukup? | |
| 4 Seberapa sulit menambahkannya nanti? | |
| **Putusan** | |

Bandingkan dengan kasus nomor 5 di Case 3 tugas (interface untuk email service yang
harus bisa diganti saat unit test). Kenapa putusannya bisa berbeda?
