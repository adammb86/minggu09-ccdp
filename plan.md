# Plan: Project Ilustrasi Materi Minggu 09 — Introduction to Design Patterns

Dokumen ini adalah draft rencana pembuatan beberapa project kecil berbahasa Java
untuk mengilustrasikan isi `09_Introduction_to_Design_Patterns__from_problems_to_patterns.md`.

## 1. Tujuan

Materi minggu 09 bergerak dari **masalah → keluarga pattern → pattern**, lalu ditutup dengan
rem pengaman **YAGNI**. Slide hanya memuat potongan kode statis, sehingga mahasiswa tidak bisa
merasakan:

- bagaimana satu baris di class diagram berubah menjadi satu baris kode,
- betapa cepat `if/else` di `total()` membengkak saat requirement bertambah,
- bahwa menambah diskon baru dengan Strategy benar-benar **0 edit** pada kode lama,
- berapa banyak file yang harus dibuka ketika abstraksi dipasang terlalu dini.

Project di bawah ini membuat semua hal tersebut bisa dijalankan dan dilihat di terminal.

## 2. Keputusan teknis (hasil konfirmasi)

| Aspek | Keputusan |
| --- | --- |
| Build | `javac`/`java` polos, tanpa dependency. Tiap project punya `run.sh` |
| JDK | 25 (tersedia di mesin ini); kode ditulis kompatibel JDK 17+ |
| Struktur | Satu folder per project, diberi nomor urut sesuai alur slide |
| Bahasa | README & komentar Bahasa Indonesia, identifier kode Bahasa Inggris |
| Output | `main()` mencetak narasi before/after + class diagram ASCII |
| Latihan | Tiap project punya folder `exercise/` berisi `EXERCISE.md` + `KUNCI_JAWABAN.md` |
| Test | Tanpa JUnit; memakai helper `assert` manual sederhana bila perlu |

Pengecualian bahasa: project 05 mengikuti slide Self Reflection yang memakai identifier
Bahasa Indonesia (`pinjam`, `Anggota`, `Buku`) agar sama persis dengan soal tugas.

## 3. Pemetaan slide → project

| Project | Slide | Pesan yang diilustrasikan |
| --- | --- | --- |
| `01-class-diagram-to-code` | 3–8 | Kotak = class, 4 panah = relasi; 5 langkah menggambar diagram |
| `02-checkout-strategy` | 9–14, 19 | V1 sederhana → V2 if/else membengkak → V3 Strategy; abstraction |
| `03-three-families` | 15–18 | Creational / Structural / Behavioral: komponen, benefit, cost |
| `04-pattern-overkill` | 20–21 | Design A (1 method) vs Design B (4 tipe) untuk denda 1%/hari; YAGNI |
| `05-library-reflection` | 25–29 | Tugas: `pinjam()` before → after, kasus kanal Telegram |
| `06-decision-checklist` | 22–23, 28 | 4 pertanyaan sebelum menambah layer; menilai 5 rencana Case 3 |

## 4. Struktur folder

```
minggu09-ccdp/
├─ 09_Introduction_to_Design_Patterns__from_problems_to_patterns.md
├─ plan.md
├─ README.md                  ← indeks + urutan pemakaian di kelas
├─ run-all.sh                 ← compile & jalankan keenam project berurutan
├─ 01-class-diagram-to-code/
│  ├─ README.md               ← diagram ASCII + tabel notasi
│  ├─ run.sh
│  ├─ src/shop/*.java
│  └─ exercise/EXERCISE.md
├─ 02-checkout-strategy/
│  ├─ README.md  run.sh
│  ├─ src/v1/*.java           ← versi awal yang benar
│  ├─ src/v2/*.java           ← if/else membengkak
│  ├─ src/v3/*.java           ← Strategy
│  ├─ src/Main.java           ← menjalankan ketiga versi + ringkasan
│  └─ exercise/
├─ 03-three-families/
│  ├─ src/creational/  src/structural/  src/behavioral/  src/Main.java
│  └─ exercise/
├─ 04-pattern-overkill/
│  ├─ src/designa/  src/designb/  src/Main.java
│  └─ exercise/
├─ 05-library-reflection/
│  ├─ src/before/  src/after/  src/Main.java
│  └─ exercise/
└─ 06-decision-checklist/
   ├─ src/checklist/*.java
   └─ exercise/
```

Konvensi `run.sh` tiap project:

```sh
javac -d out $(find src -name '*.java') && java -cp out Main
```

## 5. Rincian tiap project

### 01 — `01-class-diagram-to-code`

**Pesan:** satu kotak diagram = satu class; empat panah = empat cara class terhubung.

Class yang dibuat (persis diagram utuh slide 7):

```
CheckoutService ----uses----> Cart ----has 1..*----> Item
      |  has                                     
      +--> «interface» DiscountStrategy <|.. MemberDiscount, FlashDiscount
      +--> «abstract»  Notification     <|-- EmailNotification, SmsNotification
```

- `Item` — contoh ketiga visibility: `-price`, `+getPrice()`, `#validate()`.
- `Cart` — association 1..* ke `Item`, method `subtotal()`.
- `CheckoutService` — `total(Cart cart)` sebagai dependency (parameter saja).
- `DiscountStrategy` (interface) + 2 implementasi → realization.
- `Notification` (abstract) + 2 subclass → inheritance.
- `Main` — mencetak tiap relasi, potongan kode penyebabnya, lalu hasil runtime.
  Ada juga demo `PremiumCart extends Cart` untuk panah inheritance pada class biasa.

**Latihan:** tambahkan `Coupon` dan tentukan panah yang benar; gambar ulang diagram
dengan 5 langkah dari slide 8.

### 02 — `02-checkout-strategy`

**Pesan:** inti sesi. Pattern lahir dari masalah, bukan dari nama.

- `v1` — `CheckoutService.total(cart)` tanpa diskon. Benar dan tidak perlu diperbaiki.
- `v2` — `total(cart, type)` dengan rantai `if/else` untuk MEMBER, FLASH, NEW_USER.
  Disertai `BugDemo` yang menunjukkan satu salah ketik (`"MEMBR"`) membuat diskon lama
  diam-diam gagal — ilustrasi poin 2 slide 12.
- `v3` — `DiscountStrategy` + `MemberDiscount`, `FlashSaleDiscount`, `NewUserDiscount`,
  `NoDiscount`. Ditambah `BirthdayDiscount` sebagai bukti "diskon baru = 1 class baru,
  0 edit" (file lain tidak disentuh).
- `Main` — menjalankan ketiga versi lalu mencetak tabel perbandingan slide 14
  (tambah diskon, risiko, testing, keterbacaan, obrolan tim) dan diagram
  "tanpa abstraction vs dengan abstraction" dari slide 19.
- Mini-test manual: tiap strategy diuji sendiri (`assertClose`) untuk menunjukkan
  "each rule can be tested alone".

**Latihan:** tambah `StudentDiscount` di v2 dan di v3, lalu catat berapa file yang berubah.

### 03 — `03-three-families`

**Pesan:** keluarga ditentukan oleh *apa yang sulit diubah*, bukan oleh nama pattern.
Semua contoh memakai domain yang sama (toko online + notifikasi) agar perbandingannya adil.

- `creational` — masalah: `new EmailSender()` tersebar di dua method.
  Solusi: satu `SenderFactory` sebagai Creator, `Sender` sebagai Product.
  Menampilkan komponen Client/Creator/Product/Concrete product dari slide 16.
- `structural` — masalah: `VendorLabelClient` milik pihak ketiga punya API aneh
  (`printLabel(LabelRequest)`), tidak boleh diedit. Solusi: `LabelPrinter` (interface kita)
  + `VendorLabelAdapter` sebagai wrapper. Mendemokan "vendor berganti → hanya wrapper berubah"
  dengan `OtherVendorAdapter`.
- `behavioral` — masalah: `CheckoutService` memanggil stok, statistik, rekomendasi
  secara berurutan. Solusi: `CheckoutListener` + beberapa listener yang bisa ditambah/dicabut.
- `Main` — tiap keluarga dicetak dalam format kartu slide: Ask → Code signal → Components →
  Benefit → Cost → Consequence, diikuti demo kode.

**Latihan:** tiga potongan kode bermasalah; mahasiswa menentukan keluarga yang tepat
(format jawaban: gejala → akar masalah → keluarga), seperti Case 1 tugas.

### 04 — `04-pattern-overkill`

**Pesan:** keduanya menghasilkan angka yang sama; yang satu meminta 4 kali lebih banyak bacaan.

- `designa` — `LateFeeCalculator.calculate(bill, days)`, satu method.
- `designb` — `PenaltyService` → `PenaltyRuleFactory` → `«interface» PenaltyRule` →
  `DailyPenaltyRule`.
- `Main` —
  1. Membuktikan output kedua desain identik untuk beberapa input.
  2. Mencetak "jejak baca": berapa file dan berapa lompatan sampai menemukan angka 1%
     (Design A: 1 langkah, Design B: 4 langkah), memakai penelusuran yang dicetak tiap kelas.
  3. Menghitung jumlah baris/file tiap desain secara literal.
  4. Menutup dengan definisi YAGNI dan catatan "refactor saat perubahan datang".
- `designb` juga menunjukkan kapan ia **layak**: ketika aturan kedua (`WeekendPenaltyRule`)
  benar-benar muncul, Design B menang. Jadi pelajaran bukan "abstraksi itu jahat",
  melainkan "waktunya yang salah".

**Latihan:** ubah aturan denda dari 1% menjadi 1,5% pada kedua desain dan catat
berapa file yang harus dibuka.

### 05 — `05-library-reflection`

**Pesan:** kerangka kerja untuk mengerjakan tugas Self Reflection, bukan jawaban jadi.

- `before` — `LayananPeminjaman.pinjam(anggota, buku, kanal)` persis slide 25, lengkap dengan
  duplikasi blok kanal di `kembalikan()`. Tiga masalah ditandai komentar `// MASALAH 1..3`.
- Demo "Case 2: kanal Telegram" — menambah Telegram pada versi `before` dan menunjukkan
  bug nyata: developer hanya memperbarui `pinjam()`, sehingga `kembalikan()` diam saja
  tanpa error. Program mencetak notifikasi yang hilang itu.
- `after` — perbaikan satu per satu: `PengirimPesanFactory` (Creational, kanal),
  `PencetakLabel` + adapter vendor (Structural), `PeristiwaPeminjaman` listener (Behavioral).
  Setelah itu Telegram = 1 class baru, 0 edit, dan `kembalikan()` ikut benar otomatis.
- `Main` — menjalankan before, menunjukkan bug Telegram, lalu after, dan mencetak
  tabel kosong Case 1 serta pertanyaan Case 4 sebagai bahan refleksi.

**Latihan:** `EXERCISE.md` berisi keempat task tugas dengan tabel siap diisi, plus
perintah "tambahkan kanal Telegram pada versi after dan buktikan tidak ada file lama berubah".

### 06 — `06-decision-checklist`

**Pesan:** alat bantu menilai usulan abstraksi (termasuk usulan dari AI).

- `Proposal` — data rencana: nama, kondisi saat ini, jumlah tempat yang ikut berubah,
  jumlah implementasi, kebutuhan test.
- `PatternChecklist` — menjawab 4 pertanyaan slide 23 dan mencetak `KEEP` / `SKIP`
  beserta alasan. Aturan keputusan diturunkan langsung dari slide 22.
- `Main` — menilai kelima rencana tabel Case 3 (termasuk kasus nomor 5 yang menarik:
  satu implementasi, tetapi perlu diganti saat unit test → tetap KEEP), lalu
  membandingkan prompt buruk vs prompt baik dari Case 4.

**Latihan:** tambahkan dua rencana baru dan prediksi hasilnya sebelum menjalankan program.

## 6. README induk

`README.md` di root berisi: ringkasan materi, tabel 6 project, urutan pemakaian di kelas
(01 → 02 → 03 → 04 → 06 → 05 sebagai tugas), dan perintah `./run-all.sh`.

## 7. Urutan pengerjaan

| # | Pekerjaan | Status |
| --- | --- | --- |
| 1 | Project 01 (fondasi notasi) | selesai |
| 2 | Project 02 (inti materi) | selesai |
| 3 | Project 03 | selesai |
| 4 | Project 04 | selesai |
| 5 | Project 06 | selesai |
| 6 | Project 05 (tugas) | selesai |
| 7 | `README.md` induk + `run-all.sh` | selesai |
| 8 | Compile & jalankan semuanya, tanpa error | selesai (`./run-all.sh`, exit 0) |
| 9 | `KUNCI_JAWABAN.md` untuk keenam project | selesai |
| 10 | Alur belajar bertahap di `README.md` induk + checkpoint tiap project | selesai |

## 8. Yang sengaja tidak dibuat

- Pattern GoF spesifik di luar Strategy (Factory Method, Adapter, Observer hanya dipakai
  sebagai contoh keluarga tanpa menyebut nama resminya) — sesuai catatan slide 16–18:
  "nama pattern spesifik dibahas di pertemuan berikutnya".
- GUI, database, atau dependency eksternal.
- Generator gambar diagram; diagram ditulis sebagai ASCII di README dan di output program.
