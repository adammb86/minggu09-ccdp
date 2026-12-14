# Kunci Jawaban 03 — Menentukan keluarga pattern

> Untuk dosen dan pemeriksaan mandiri **setelah** latihan dikerjakan.

## Latihan 1: tiga potongan kode

### Potongan A — `ReportService` dengan pilihan format

| | Jawaban |
| --- | --- |
| Gejala | Blok `if` yang memilih `new PdfWriter()` / `new ExcelWriter()` disalin di tiga method (`harian`, `bulanan`, `tahunan`) |
| Akar masalah | Pengetahuan "format mana memakai class mana" tersebar di tiga tempat. Satu format baru = tiga tempat harus diubah, dan yang terlupa tidak menimbulkan error |
| Keluarga | **Creational** — pertanyaannya "siapa yang membuat objek, dan bagaimana?" |
| Yang ditambahkan | `«interface» ReportWriter` (product) + `ReportWriterFactory` (creator). `ReportService` meminta ke factory, tidak lagi menulis `new` |

Sinyal kodenya persis yang disebut slide 15: **banyak `if/else` di sekitar `new`**.

### Potongan B — `PaymentService` memanggil gateway langsung

| | Jawaban |
| --- | --- |
| Gejala | Detail API vendor (`MidtransPayload`, satuan sen, format timestamp) muncul di dalam logika pembayaran kita |
| Akar masalah | Class kita terikat pada bentuk class pihak ketiga yang tidak bisa kita edit, padahal gateway akan diganti |
| Keluarga | **Structural** — pertanyaannya "bagaimana class disusun bersama?" |
| Yang ditambahkan | `«interface» PaymentGateway` (`bayar(double jumlah)` dalam rupiah) + `MidtransGatewayAdapter` sebagai wrapper. Konversi ke sen dan penyusunan payload pindah ke dalam adapter |

Catatan penting: yang membuat usulan ini **layak hari ini** bukan sekadar "APInya jelek",
melainkan fakta bahwa penggantian gateway **sudah dijadwalkan** (lihat project 06,
rencana nomor 2). Kalau tidak ada rencana apa pun, usulan ini masuk wilayah project 04.

### Potongan C — `OrderService.selesaikan()` yang terus bertambah

| | Jawaban |
| --- | --- |
| Gejala | Satu method memanggil lima class berurutan, dan daftarnya bertambah tiap minggu |
| Akar masalah | Satu class memegang semua efek samping penyelesaian order. Tidak ada yang bisa dimatikan saat testing, dan tiap penambahan mengedit method yang sama |
| Keluarga | **Behavioral** — pertanyaannya "bagaimana objek berbicara dan berbagi tugas?" |
| Yang ditambahkan | `«interface» OrderCompletedListener` + satu listener per efek samping. `OrderService` hanya menyimpan daftar listener dan memanggilnya |

Pertanyaan lanjutan untuk diskusi: apakah **urutan** pemanggilan penting?
Jika ya (misal invoice harus terbit sebelum email struk), sebutkan bahwa urutan kini
ditentukan oleh urutan pendaftaran — dan itu harus didokumentasikan, karena menjadi
*cost* yang disebut slide 18: "alur tersebar sehingga bug lebih lama dicari".

### Ringkasan pembeda

| Yang sulit diubah | Keluarga |
| --- | --- |
| cara objek **dibuat** | Creational |
| cara class **disambungkan** | Structural |
| cara objek **berbagi tugas / berkomunikasi** | Behavioral |

## Latihan 2: kerjakan di kode

Kriteria penilaian (bukan satu jawaban tunggal):

1. Ada versi `before` yang **benar-benar bisa dijalankan** dan memperlihatkan masalahnya,
   bukan sekadar komentar "ini jelek".
2. Ada versi `after` yang memperbaiki **satu** masalah saja, tidak sekaligus tiga.
3. `Main` mencetak perbandingan yang bisa dilihat, misalnya jumlah tempat yang berubah
   atau bug yang muncul di versi before.
4. Mahasiswa bisa menyebut *cost*-nya, bukan hanya benefitnya.

Contoh paling mudah dinilai: potongan A, karena bugnya bisa ditunjukkan secara nyata
(format baru didaftarkan di satu method, dua method lain diam tanpa error) — sama persis
dengan demo `OrderServiceBefore` pada project ini.

## Latihan 3: pertanyaan jebakan

> *"Berarti kita cuma memindahkan if/else, tidak menyelesaikan apa-apa."*

Tiga alasan bahwa pemindahan itu bermakna:

1. **Isi cabangnya berbeda jenis.** Di `OrderServiceBefore`, cabang berisi keputusan
   *plus* pemanggilan. Di `SenderFactory`, cabang hanya memilih objek; logika pengiriman
   ada di class masing-masing dan tidak ikut tersentuh saat daftar kanal berubah.
2. **Jumlah tempatnya berubah dari banyak jadi satu.** Buktinya ada di output program:
   kanal `telegram` yang didaftarkan hanya di `confirm()` membuat `cancel()` diam tanpa
   error. Setelah ada factory, satu pendaftaran membuat kedua method benar sekaligus.
3. **Ketergantungan client berubah.** `OrderServiceAfter` tidak lagi menyebut nama satu
   pun class kanal, sehingga saat unit test ia bisa diberi factory palsu. Sebelumnya
   mustahil, karena `new EmailSender()` tertulis di dalam methodnya.

**Kondisi di mana teman Anda benar:** jika kanalnya hanya satu (misal email saja) dan
pemilihannya tidak terduplikasi di mana pun, maka `SenderFactory` adalah class yang hanya
meneruskan panggilan — tepat seperti `PenaltyRuleFactory` pada project 04, dan masuk ke
tanda "berlebihan" nomor 3 pada slide 22.

Jawaban terbaik menyebutkan bahwa yang membenarkan factory di project ini adalah
**duplikasi yang sudah terjadi**, bukan keindahan strukturnya.
