# Latihan 06 — Menilai usulan abstraksi

## Latihan 1: prediksi dulu, jalankan kemudian

Tambahkan dua `Proposal` berikut di `src/Main.java`. **Tulis prediksi Anda dulu**,
baru jalankan `./run.sh`.

| No | Rencana | Kondisi | Prediksi | Hasil program |
| --- | --- | --- | --- | --- |
| 6 | Interface `Repository` untuk akses database | satu implementasi MySQL, tetapi test butuh versi in-memory | | |
| 7 | `AbstractBaseService` yang diwarisi semua service | agar "rapi", belum ada perilaku bersama | | |

Jika prediksi dan hasil berbeda, siapa yang salah: Anda atau aturannya?
Perbaiki yang mana?

## Latihan 2: aturan yang belum ditangani

`PatternChecklist` belum memperhitungkan beberapa hal, misalnya:

- lapisan dibutuhkan karena **aturan regulasi** (audit trail wajib),
- lapisan dibutuhkan karena **tim lain** sudah memakai interfacenya,
- lapisan membuat kode **lebih sulit** dibaca pemula padahal masalahnya nyata.

Pilih satu, tambahkan field baru di `Proposal`, dan ubah `PatternChecklist`
agar memperhitungkannya. Tulis alasan desain Anda di komentar.

## Latihan 3: lima rencana versi Anda sendiri

Ambil satu project yang pernah Anda kerjakan. Tulis lima usulan abstraksi yang
pernah muncul (atau yang Anda sesali), isi faktanya, dan jalankan checklist.

| No | Rencana | Fakta | Putusan | Setuju? |
| --- | --- | --- | --- | --- |
| 1 | | | | |
| 2 | | | | |
| 3 | | | | |
| 4 | | | | |
| 5 | | | | |

## Latihan 4: prompt review

Tulis ulang prompt buruk berikut menjadi prompt baik, lengkap dengan masalah nyata,
perubahan yang diantisipasi, dan batasan:

> "Refactor class ini supaya lebih clean code dan pakai design pattern."

Lalu jelaskan: bagian mana dari hasil AI yang akan Anda tolak lebih dulu, dan kenapa.
