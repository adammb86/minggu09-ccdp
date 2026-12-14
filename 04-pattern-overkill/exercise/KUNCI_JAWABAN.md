# Kunci Jawaban 04 — Biaya sebuah abstraksi

> Untuk dosen dan pemeriksaan mandiri **setelah** latihan dikerjakan.

## Latihan 1: ubah tarif denda 1% → 1,5%

| | Desain A | Desain B |
| --- | --- | --- |
| File yang dibuka untuk **mencari** tempatnya | 1 (`LateFeeCalculator.java`) | 4 (`PenaltyService` → `PenaltyRuleFactory` → `PenaltyRule` → `DailyPenaltyRule`) |
| File yang **diubah** | 1 | 1 (`DailyPenaltyRule.java`) |
| Waktu | satu langkah | empat lompatan sebelum sampai ke angka |

**Jawaban pertanyaannya: tidak, abstraksi Desain B sama sekali tidak membantu untuk
perubahan jenis ini.** Jumlah file yang diubah sama-sama satu; yang berbeda hanya ongkos
mencarinya. Untuk perubahan "ganti angka pada satu-satunya aturan", lapisan tambahan
murni menjadi biaya.

Poin diskusi: inilah bedanya **mengubah parameter aturan yang sama** dengan
**menambah aturan baru**. Abstraksi dirancang untuk yang kedua.

## Latihan 2: denda maksimal 20% dari nilai tagihan

| | Desain A | Desain B |
| --- | --- | --- |
| Di mana aturan ini ditaruh? | di dalam `calculate()`: `Math.min(bill.amount() * 0.2, hasil)` | ada tiga kemungkinan, dan itu bagian dari soalnya |
| Apakah aturan lama berisiko rusak? | ya, karena satu method kini memegang dua aturan — tetapi hanya ada satu pemanggil, jadi risikonya kecil dan terlihat | tergantung pilihan di bawah |

Tiga kemungkinan pada Desain B:

1. **Di dalam `DailyPenaltyRule`** — paling mudah, tetapi aturan "maksimal 20%" jadi
   tersembunyi di satu implementasi. Saat `WeekendPenaltyRule` muncul, aturan itu harus
   disalin: duplikasi baru.
2. **Di `PenaltyService` setelah `rule.apply()`** — berlaku untuk semua aturan sekaligus.
   Ini jawaban terbaik, dan menunjukkan pemahaman bahwa batas atas adalah **kebijakan**,
   bukan **cara menghitung**.
3. **Sebagai `PenaltyRule` pembungkus** (`CappedPenaltyRule` yang membungkus rule lain) —
   paling fleksibel, tetapi menambah satu lapisan lagi di atas lapisan yang pada Latihan 1
   terbukti sudah mahal. Layak hanya jika batas atasnya berbeda-beda per aturan.

### Pola yang harus ditemukan mahasiswa

Bandingkan Latihan 1 dan 2:

| Jenis perubahan | Dibantu abstraksi? |
| --- | --- |
| Mengubah **angka** pada aturan yang sudah ada | Tidak. Abstraksi hanya menambah ongkos mencari |
| Menambah **aturan baru yang hidup berdampingan** dengan aturan lama | Ya. Inilah yang membuat Desain B akhirnya menang di bagian 5 program |
| Menambah **kebijakan yang berlaku untuk semua aturan** | Sebagian. Butuh satu tempat di atas semua aturan, bukan interface baru |

Kalimat kuncinya: **abstraksi membantu perubahan yang menambah variasi, bukan perubahan
yang mengubah isi satu-satunya varian.**

## Latihan 3: ukur sendiri

Angka dari `./run.sh` (akan sama persis bila kode belum diubah):

1. **Desain B = 4 langkah baca.** Ya, satu di antaranya tidak mengandung logika sama
   sekali: `PenaltyRule.java` hanya berisi tanda tangan method. Pembaca tetap wajib
   membukanya untuk tahu apa yang dicari berikutnya.
2. **+55 baris.** Desain A 17 baris (1 file), Desain B 72 baris (4 file), untuk perilaku
   yang identik — dibuktikan bagian 1 program: semua kombinasi tagihan × hari menghasilkan
   angka yang sama.
3. **3 menit hilang per orang per pencarian.** Terdengar sepele, tetapi kalikan dengan
   jumlah anggota tim, jumlah aturan bisnis, dan jumlah kali kode itu dibaca sepanjang
   umur proyek. Itulah bentuk konkret dari biaya *Read* pada slide 21.

Jawaban yang baik menambahkan: biaya ini dibayar **berulang kali oleh pembaca**,
sementara keuntungan abstraksi hanya dinikmati **sekali saat perubahan datang** —
dan di kasus ini perubahannya belum pernah datang.

## Latihan 4: `ReportExporter` dengan satu implementasi

| Pertanyaan | Jawaban |
| --- | --- |
| 1 Masalah apa yang diselesaikan hari ini? | Tidak ada. Hanya ada `PdfReportExporter`, dan tidak ada duplikasi di mana pun |
| 2 Perubahan mana yang jadi lebih mudah? | Tidak ada yang sudah pasti. "Nanti pasti ada Excel" adalah tebakan, bukan jadwal |
| 3 Apakah versi sederhana sudah cukup? | Ya — satu class `PdfReportExporter` tanpa interface |
| 4 Seberapa sulit menambahkannya nanti? | Mudah. Saat Excel benar-benar diminta, extract interface dari class yang sudah ada (IDE melakukannya dalam hitungan detik) |
| **Putusan** | **SKIP.** Tanda "berlebihan" nomor 2 pada slide 22: ada hanya untuk "siapa tahu nanti" |

**Kenapa putusannya berbeda dengan kasus email service (Case 3 nomor 5)?**

Keduanya sama-sama "interface dengan satu implementasi". Pembedanya:

| | `ReportExporter` | Interface email service |
| --- | --- | --- |
| Konsumen kedua | belum ada, baru diperkirakan | **sudah ada hari ini: unit test** |
| Bukti kebutuhannya | "nanti pasti" | test tidak bisa ditulis tanpa itu, dan itu bisa dibuktikan sekarang |
| Jenis alasan | tebakan masa depan | masalah hari ini |

Kalimat yang ingin didengar: **unit test adalah implementasi kedua.** Begitu sebuah
interface punya dua pemakai nyata, ia berhenti menjadi "interface dengan satu
implementasi" — dan pembenarannya tidak lagi bergantung pada ramalan.
