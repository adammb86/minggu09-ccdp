# Minggu 09 — Introduction to Design Patterns: from problems to patterns

Enam project kecil berbahasa Java untuk mengilustrasikan materi
[`09_Introduction_to_Design_Patterns__from_problems_to_patterns.md`](09_Introduction_to_Design_Patterns__from_problems_to_patterns.md).

Slide hanya memuat potongan kode statis. Project ini membuat klaim-klaim di slide bisa
**dijalankan dan dibuktikan di terminal**: bahwa satu salah ketik benar-benar merusak
diskon lama, bahwa diskon baru benar-benar nol edit, dan bahwa Desain B benar-benar
memaksa empat file dibuka untuk satu rumus.

## Prasyarat

JDK 17 atau lebih baru. Tidak ada dependency, tidak perlu Maven/Gradle.

```sh
java -version
```

## Cara menjalankan

```sh
./run-all.sh                     # keenam project berurutan
./02-checkout-strategy/run.sh    # satu project saja
```

## Daftar project

| Project | Slide | Pesan utama |
| --- | --- | --- |
| [`01-class-diagram-to-code`](01-class-diagram-to-code/) | 3–8 | Satu kotak = satu class; tiap panah punya satu baris kode penyebabnya |
| [`02-checkout-strategy`](02-checkout-strategy/) | 9–14, 19 | **Inti sesi.** if/else → Strategy, dengan bukti bug dan bukti nol edit |
| [`03-three-families`](03-three-families/) | 15–18 | Creational / Structural / Behavioral: komponen, benefit, cost |
| [`04-pattern-overkill`](04-pattern-overkill/) | 20–21, 23 | Hasil sama, biaya baca 4×. YAGNI dan kapan abstraksi justru menang |
| [`06-decision-checklist`](06-decision-checklist/) | 22–23, 28 | Menilai usulan abstraksi dengan fakta, bukan opini |
| [`05-library-reflection`](05-library-reflection/) | 25–29 | Bahan tugas Self Reflection: `pinjam()` before → after |

---

# Alur belajar

Urutan folder **bukan** urutan belajar. Nomor 06 dikerjakan **sebelum** 05, karena
Case 3 dan Case 4 pada tugas memakai checklist dari project tersebut.

```
       01 ────> 02 ────> 03 ────> 04 ────> 06 ────> 05
     notasi   kenapa   ke mana   kapan    layak?   tugas
     diagram  butuh?   arahnya   jangan?           mandiri
       │        │        │         │         │        │
       │        │        │         │         │        └─ dikumpulkan sebelum pertemuan 10
       │        │        │         │         └─ alat putusan, termasuk untuk kode AI
       │        │        │         └─ rem pengaman: YAGNI
       │        │        └─ tiga keluarga: arah solusi
       │        └─ masalah nyata melahirkan pattern
       └─ bahasa untuk membaca semua diagram berikutnya
```

Total waktu perkiraan: **±3,5 jam** untuk 01–04 dan 06 (bisa dibagi dua sesi),
ditambah tugas mandiri 05.

## Cara mengerjakan setiap project (pola yang sama)

```
1. BACA README project          -> tahu pesan apa yang sedang dibuktikan
2. JALANKAN ./run.sh            -> lihat buktinya di terminal
3. BACA kode sambil membandingkan dengan output
4. KERJAKAN exercise/EXERCISE.md
5. COCOKKAN dengan exercise/KUNCI_JAWABAN.md
6. JAWAB checkpoint di akhir README project
```

Aturan yang penting: **kerjakan latihan sebelum membuka kunci jawaban.** Pada project 02,
04, dan 05, membaca kunci lebih dulu akan menghapus efek kejutnya — dan efek kejut itulah
isi pelajarannya.

## Tahap 1 — `01-class-diagram-to-code` (±30 menit)

**Tujuan:** bisa membaca class diagram, karena semua pattern setelah ini dijelaskan
dengan diagram.

| Langkah | Yang dilakukan |
| --- | --- |
| Jalankan | `./01-class-diagram-to-code/run.sh` |
| Amati | bagian 3: tiap panah dipasangkan dengan satu baris kode penyebabnya |
| Baca kode | `src/shop/CheckoutService.java` — satu class berisi association **dan** dependency sekaligus |
| Latihan | 3 latihan; nomor 1 soal cepat, nomor 2 menulis `Coupon`, nomor 3 memakai lima langkah slide 8 |

**Berhenti dan pastikan paham:** bedanya *field* (association, garis tegas) dan
*parameter* (dependency, garis putus-putus). Ini satu-satunya hal dari tahap 1 yang
dipakai di semua tahap berikutnya.

## Tahap 2 — `02-checkout-strategy` (±45 menit) — inti sesi

**Prasyarat:** tahap 1 selesai.
**Tujuan:** merasakan sendiri kenapa pattern dibutuhkan, lewat satu kasus yang berkembang.

| Langkah | Yang dilakukan |
| --- | --- |
| Jalankan | `./02-checkout-strategy/run.sh` |
| Amati 1 | bagian "BUKTI MASALAH 2": satu huruf (`"MEMBR"`) membuat diskon member diam-diam berhenti, tanpa error apa pun |
| Amati 2 | bagian "UJI KLAIM": `BirthdayDiscount.java` ditambahkan, **nol** file lama berubah |
| Baca kode | `src/v1` → `src/v2` → `src/v3`, berurutan. Jangan loncat ke v3 |
| Latihan | nomor 1 wajib (tambah diskon pelajar di v2 **dan** v3, lalu hitung sendiri selisih biayanya) |

**Pesan yang harus terbawa:** urutan berpikirnya adalah
*masalah → keluarga → nama pattern*. Nama datang terakhir. Mahasiswa yang membalik
urutan ini akan menghasilkan project 04.

## Tahap 3 — `03-three-families` (±40 menit)

**Prasyarat:** tahap 2 selesai, terutama bagian "akar masalah → keluarga".
**Tujuan:** bisa menentukan arah solusi dari gejala di kode.

| Langkah | Yang dilakukan |
| --- | --- |
| Jalankan | `./03-three-families/run.sh` |
| Amati | pada bagian Creational: kanal `telegram` didaftarkan di satu method saja, method lain **diam tanpa error** — bug yang sama akan muncul lagi di tugas |
| Baca kode | pilih satu keluarga, baca pasangan `*Before` dan `*After`-nya |
| Latihan | nomor 1 wajib (tiga potongan kode → tentukan keluarganya) |

**Berhenti dan pastikan paham:** pertanyaan pembedanya adalah
*apa yang sulit diubah* — cara objek dibuat, cara class disambungkan, atau cara objek
berbagi tugas.

## Tahap 4 — `04-pattern-overkill` (±40 menit)

**Prasyarat:** tahap 2 dan 3, agar kontrasnya terasa.
**Tujuan:** menyeimbangkan tahap 2–3. Setelah tahu pattern itu berguna, sekarang tahu
kapan ia merugikan.

| Langkah | Yang dilakukan |
| --- | --- |
| Jalankan | `./04-pattern-overkill/run.sh` |
| Amati 1 | bagian 1: kedua desain menghasilkan angka identik |
| Amati 2 | bagian 2: jejak baca 1 langkah vs 4 langkah, dicatat program saat berjalan |
| Amati 3 | bagian 5: begitu aturan kedua benar-benar datang, Desain B berbalik menang |
| Latihan | nomor 1 dan 2 wajib — bandingkan jawabannya untuk menemukan pola jenis perubahan |

**Pesan yang harus terbawa:** yang salah bukan abstraksinya, melainkan **waktunya**.
Dan karena menambahkannya belakangan ternyata murah, menunggu adalah keputusan rasional.

## Tahap 5 — `06-decision-checklist` (±35 menit)

**Prasyarat:** tahap 2–4. Tanpa itu, checklist ini hanya terasa seperti daftar aturan.
**Tujuan:** punya prosedur putusan yang bisa dipakai di review kode, termasuk kode AI.

| Langkah | Yang dilakukan |
| --- | --- |
| Jalankan | `./06-decision-checklist/run.sh` |
| Amati | rencana nomor 3 dan nomor 5: sama-sama "interface dengan satu implementasi", putusannya berlawanan |
| Baca kode | `src/checklist/PatternChecklist.java` — aturannya sengaja pendek dan transparan |
| Latihan | nomor 1 wajib, **prediksi dulu baru jalankan**. Program ini punya cacat yang memang harus ketahuan |

**Pesan yang harus terbawa:** checklist adalah alat bantu berpikir, bukan hakim.
Kalau alasan Anda kuat dan program menjawab lain, yang diperbaiki adalah programnya —
sikap yang sama persis harus dipakai terhadap rekomendasi AI.

## Tahap 6 — `05-library-reflection` (tugas mandiri)

**Prasyarat:** seluruh tahap sebelumnya, terutama 06.
**Dikumpulkan:** sebelum pertemuan 10.

| Langkah | Yang dilakukan |
| --- | --- |
| Jalankan | `./05-library-reflection/run.sh`, berhenti membaca di bagian "CASE 2" |
| Kerjakan | Case 1 dan Case 2 **sebelum** membuka `src/after/` |
| Kerjakan | Case 3 dengan empat pertanyaan slide 23, baru bandingkan dengan project 06 |
| Kerjakan | Case 4, lalu baca `src/after/` sebagai pembanding, bukan sebagai contekan |

Perhatikan bahwa `perpustakaan.Denda` **sengaja tidak diubah** di versi after.
Mahasiswa yang me-refactor semuanya kehilangan poin: menahan diri adalah bagian dari
materi minggu ini.

---

## Kunci jawaban

Setiap project punya dua file di folder `exercise/`:

| File | Untuk siapa |
| --- | --- |
| `EXERCISE.md` | mahasiswa — soal dan tabel yang harus diisi |
| `KUNCI_JAWABAN.md` | pemeriksaan mandiri setelah mengerjakan, dan pegangan dosen |

Khusus [`05-library-reflection/exercise/KUNCI_JAWABAN.md`](05-library-reflection/exercise/KUNCI_JAWABAN.md),
isinya **rubrik penilaian (total 100) + contoh jawaban bernilai penuh**, karena project
itu adalah tugas yang dinilai. Sebaiknya tidak dibagikan sebelum batas pengumpulan.

Pada kunci jawaban 01–04 dan 06, jawabannya dilengkapi alasan dan **kesalahan umum**,
sehingga bisa dipakai langsung sebagai bahan pembahasan di kelas.

## Pembagian untuk kelas 2 × 100 menit

| Sesi | Isi | Catatan |
| --- | --- | --- |
| Sesi 1 | Tahap 1–2 (`01`, `02`) | sebagian besar waktu di project 02 |
| Sesi 2 | Tahap 3–5 (`03`, `04`, `06`) | akhiri dengan membagikan tugas (`05`) |

Jika waktunya hanya satu sesi, urutan minimum yang tetap utuh ceritanya adalah
**02 → 04**: kenapa pattern dibutuhkan, lalu kenapa ia tidak selalu dibutuhkan.

## Struktur tiap project

```
NN-nama-project/
├─ README.md            ringkasan, diagram ASCII, peta file -> notasi, checkpoint
├─ run.sh               compile + jalankan
├─ src/                 kode (satu package per varian: v1/v2/v3, before/after, dst.)
└─ exercise/
   ├─ EXERCISE.md       soal untuk mahasiswa
   └─ KUNCI_JAWABAN.md  kunci + alasan + kesalahan umum
```

## Konvensi

- Komentar dan README memakai Bahasa Indonesia; identifier memakai Bahasa Inggris.
  **Kecuali project 05**, yang mengikuti soal tugas (`pinjam`, `Anggota`, `Buku`).
- Tidak ada library eksternal. Pengujian memakai `assert` manual sederhana.
- Nama pattern GoF resmi sengaja dibatasi pada **Strategy** saja, sesuai catatan
  slide 16–18: minggu ini membahas *keluarga*-nya, nama pattern spesifik minggu depan.

## Benang merah keenam project

```
masalah nyata  ->  keluarga pattern  ->  nama pattern
     ^                                        |
     |                                        v
     +------  YAGNI & 4 pertanyaan  <----  layak atau berlebihan?
```

Pesan yang diulang di semua project: **nama pattern datang terakhir.**
Kalau dimulai dari nama, yang dihasilkan adalah project 04 — empat file untuk
satu baris perhitungan.

## Rencana pengembangan

Lihat [`plan.md`](plan.md) untuk rancangan awal dan keputusan desainnya.
