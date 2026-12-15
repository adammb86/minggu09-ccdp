# 🎯 Minggu 09 — Introduction to Design Patterns

> *"Kenapa sih kita butuh design pattern? Dan kapan jangan dipakai?"*

Dua pertanyaan itu yang akan kita jawab minggu ini. Bukan dengan slide saja, tapi dengan
**kode yang bisa kamu jalankan sendiri** di laptopmu.

---

## ❓ Emang kenapa harus belajar ini?

Coba bayangkan: kamu sudah dua jam nulis kode untuk fitur baru. Kamu jalankan, berhasil.
Tapi besoknya, marketing minta fitur tambahan. Kamu buka lagi file yang sama, tambah
`if` lagi, `if` lagi. Seminggu kemudian, ada bug di fitur yang tadinya sudah beres.
Kamu tidak sengaja merusaknya — cuma karena satu huruf.

Nah, yang akan kita pelajari minggu ini adalah **cara menulis kode yang aman untuk
diubah**. Design pattern bukan mantra ajaib, tapi cetak biru yang sudah terbukti
menyelesaikan masalah seperti ini. Dan yang lebih penting: kita juga akan belajar
**kapan pattern justru bikin ribet sendiri**.

---

## 🖥️ Yang kamu butuhkan

Cuma dua hal:

1. **JDK 17 atau lebih baru** — cek dengan `java -version` di terminal
2. **IntelliJ IDEA** (Community Edition gratis, cukup) — atau terminal biasa juga bisa

Nggak perlu install Maven, Gradle, atau library apa pun. Projek ini **plain Java**.

---

## 🚀 Cara menjalankan

Pilih salah satu:

### Kalau pakai IntelliJ IDEA (disarankan)

Baca **[`BUKA_DI_INTELLIJ.md`](BUKA_DI_INTELLIJ.md)** — ada panduan lengkap dengan gambar.

Ringkasnya:
1. **Jangan buka folder root** `minggu09-ccdp` (nanti error *duplicate class*)
2. Buka folder project yang spesifik, misal `02-checkout-strategy`
3. Cari `Main.java` di package `week02` → klik ▶️ Run
4. Giliran project lain: File → Open → pilih folder project berikutnya

### Kalau pakai terminal

```sh
./run-all.sh                        # keenamnya sekaligus
./02-checkout-strategy/run.sh       # satu project saja
```

---

## 📦 Enam project yang akan kamu kerjakan

| No | Project | Intinya |
|:-:|--- |--- |
| 01 | [class-diagram-to-code](01-class-diagram-to-code/) | Gimana cara baca UML class diagram, biar nanti nggak bingung lihat diagram pattern |
| 02 | [checkout-strategy](02-checkout-strategy/) | **Yang paling penting.** Lihat sendiri gimana satu `if/else` bisa berubah jadi berantakan — terus diperbaiki pakai Strategy |
| 03 | [three-families](03-three-families/) | Tiga "keluarga" pattern: Creational, Structural, Behavioral. Kapan pilih yang mana? |
| 04 | [pattern-overkill](04-pattern-overkill/) | **Jebakan Batman.** Pattern yang dipasang sebelum waktunya. Hasilnya sama, tapi harus baca 4× lebih banyak file 🙃 |
| 06 | [decision-checklist](06-decision-checklist/) | Tool buat ngecek: "pattern ini layak nggak sih dipasang sekarang?" — termasuk buat nge-review kode dari AI |
| 05 | [library-reflection](05-library-reflection/) | **Tugas kamu.** Kerjakan setelah paham lima project di atas |

> ⚠️ **Perhatikan:** project 06 dikerjakan dulu sebelum 05, walaupun nomornya setelah.
> Soalnya Case 3 dan Case 4 di tugas 05 pakai checklist dari project 06.

---

## 🗺️ Peta perjalananmu

Ini urutan belajarnya. Jangan diloncat-loncat — tiap project butuh pemahaman dari
project sebelumnya.

```
 ①            ②             ③             ④            ⑥            ⑤
Notasi  →   Kenapa   →  Ke mana  →  Kapan      →  Layak    →  Tugas
diagram     butuh?       arahnya?     JANGAN?       nggak?      mandiri
                                                      │
                                          pakai 4 pertanyaan  │
                                          + alat dari project  │
                                          sebelumnya           │
                                                               │
                                          ✋ dikumpulkan sebelum│
                                             pertemuan ke-10  ⬅┘
```

Total waktu: **±3,5 jam** untuk project 01–04 dan 06 (bisa dikerjakan nyicil 2-3 hari),
ditambah tugas mandiri 05.

---

## ✍️ Cara mengerjakan tiap project

Semua project punya pola yang sama. Ikuti 6 langkah ini:

| # | Langkah | Kenapa |
|:-:|--- |--- |
| 1 | 📖 **Baca README** projectnya | Biar tahu pesan apa yang mau dibuktikan. Jangan asal run. |
| 2 | ▶️ **Jalankan `./run.sh`** | Lihat buktinya di terminal. Outputnya sengaja didesain kayak cerita. |
| 3 | 🔍 **Baca kode sambil** bandingkan dengan output | Kode mana yang menghasilkan output yang mana? |
| 4 | ✏️ **Kerjakan `exercise/EXERCISE.md`** | Jangan buka kunci dulu. |
| 5 | ✅ **Cocokkan dengan `exercise/KUNCI_JAWABAN.md`** | Baca juga "kesalahan umum"-nya — seringkali lebih berguna daripada jawabannya. |
| 6 | ❓ **Jawab checkpoint** di akhir README tiap project | Kalau nggak bisa jawab, berarti ada yang kelewat. Ulangi. |

> 🛑 **Aturan penting:** kerjakan latihan dulu, baru buka kunci jawaban.
> Di project 02, 04, dan 05, efek kejutnya justru bagian paling berharga dari
> pelajarannya.

---

## 📚 Detail per tahap

### ① `01-class-diagram-to-code` (±30 menit)

> **Tujuan:** setelah ini, kamu bisa baca diagram class UML — bahasa yang dipakai di
> semua pattern setelahnya.

Jalanin programnya dan perhatikan bagian 3: tiap panah di diagram dipasangkan dengan
**satu baris kode penyebabnya**. Association = field. Dependency = parameter.
Inheritance = extends. Realization = implements.

Kalimat yang harus bisa kamu jelaskan setelah tahap ini:

> *"Association itu panah tegas karena objeknya disimpan sebagai field (has-a). Dependency itu panah putus-putus karena objeknya cuma dipakai sebentar sebagai parameter (uses)."*

---

### ② `02-checkout-strategy` (±45 menit)

> **Tujuan:** ini inti dari seluruh materi minggu ini. Kamu akan lihat kode berevolusi
> dari sederhana → berantakan → diperbaiki.

Yang wajib kamu perhatikan pas jalanin:

1. **Bagian "BUKTI MASALAH 2":** developer nambah diskon ulang tahun, tapi nggak sengaja
   ngetik `"MEMBR"` (harusnya `"MEMBER"`). Hasilnya? Fitur baru jalan, fitur lama
   diam-diam rusak. **Tanpa error, tanpa exception.** Coba bayangkan kalau ini di
   production dan baru ketahuan seminggu kemudian.
2. **Bagian "UJI KLAIM":** `BirthdayDiscount.java` ditambahkan paling akhir.
   File lain? **Nggak ada yang diubah satu pun.** Bandingkan tadi: nambah diskon di
   versi 2 harus bedah method `total()`.

Kunci dari tahap ini: **nama pattern datang terakhir.**
Urutannya selalu: masalah → keluarga → nama. Kalau kamu mulai dari nama ("aku mau
pakai Strategy"), yang terjadi adalah project 04 — abstraksi tanpa masalah.

---

### ③ `03-three-families` (±40 menit)

> **Tujuan:** bisa menentukan "harus lari ke arah mana" pas lihat kode yang bermasalah.

Tiga keluarga dan pertanyaan pembedanya:

| Kalau yang sulit diubah adalah... | Jawabannya ada di keluarga... |
|---|---|
| Gimana cara **membuat** objek? (banyak `new` bertebaran) | **Creational** |
| Gimana cara **menyambungkan** class? (API vendor nggak cocok) | **Structural** |
| Gimana cara objek **berbagi tugas**? (satu method manggil banyak class) | **Behavioral** |

Bacain pasangan file `*Before` dan `*After` di tiap keluarga. Polanya selalu:
*sebelum* ada masalah nyata, *sesudah* masalahnya hilang — dengan harga beberapa
class tambahan.

---

### ④ `04-pattern-overkill` (±40 menit)

> **Tujuan:** ini rem-nya. Setelah di tahap 2-3 kamu belajar bahwa pattern itu berguna,
> sekarang belajar kapan pattern justru **merugikan**.

Ceritanya: cuma ada satu aturan denda (1% per hari), dan tidak ada rencana nambah.

- **Desain A:** satu method. Total 17 baris.
- **Desain B:** empat class (service, factory, interface, implementasi). Total 72 baris.

Keduanya menghasilkan **angka yang persis sama**. Tapi kalau kamu disuruh cari
"di mana sih rumus 1%-nya?", Desain A butuh buka 1 file, Desain B butuh buka 4 file.

Pelajaran pentingnya: **bukan abstraksinya yang salah, tapi waktunya.**
Begitu aturan kedua benar-benar datang (lihat bagian 5 program), Desain B malah
menang. Dan ternyata: nambahin interface belakangan itu gampang banget. Jadi nggak
ada alasan buat pasang dari awal "siapa tahu nanti perlu".

---

### ⑥ `06-decision-checklist` (±35 menit)

> **Tujuan:** punya prosedur buat mutusin "dipasang apa nggak nih?". Berguna banget
> pas review kode — termasuk kode dari ChatGPT/Copilot.

Program ini menilai 5 usulan abstraksi dan ngasih putusan KEEP atau SKIP.

Yang paling menarik: **rencana nomor 3 dan nomor 5.** Keduanya sama-sama "interface
dengan satu implementasi", tapi putusannya **berlawanan**.

| Nomor 3: Interface aturan denda | Nomor 5: Interface layanan email |
|---|---|
| Satu aturan, nggak ada rencana berubah | Satu implementasi, tapi butuh diganti pas unit test |
| ➜ **SKIP** (berlebihan) | ➜ **KEEP** (layak) |

Pembedanya: nomor 5 punya **pemakai kedua yang nyata hari ini**, yaitu unit test.
Nomor 3 nggak punya siapa-siapa.

⚠️ **Yang seru:** program ini sengaja punya cacat di logika `PatternChecklist`-nya.
Coba kerjakan Latihan 1: prediksi dulu baru jalankan. Kalau hasilnya beda dari
prediksimu, cari tahu kenapa — bisa jadi kamu yang salah, bisa jadi programnya yang
perlu diperbaiki.

---

### ⑤ `05-library-reflection` (tugas mandiri)

> **Dikumpulkan:** sebelum pertemuan 10.
> **Nilai:** total 100 poin (rubrik ada di `KUNCI_JAWABAN.md`)

Ini tugas yang menguji pemahaman kamu dari kelima project sebelumnya. Kamu akan
dikasih method `pinjam()` dari sistem perpustakaan — method yang sudah mulai
bermasalah — lalu menjawab empat case:

| Case | Yang diminta | Bobot |
|:---:|---|:---:|
| 1 | Temukan 3 bagian kode yang bikin perubahan susah. Tentukan akar masalah & keluarganya | 30 |
| 2 | Perpustakaan nambah kanal Telegram. Berapa tempat harus berubah? Apa risikonya? | 20 |
| 3 | Nilai 5 usulan abstraksi: pasang apa skip? (pakai 4 pertanyaan slide 23) | 30 |
| 4 | Tulis ulang prompt AI yang jelek jadi prompt yang bagus. Susun cara review hasilnya | 20 |

**Cara yang benar:** baca `src/before/`, jalankan program (berhenti di bagian Case 2),
kerjakan Case 1-4 **sebelum** ngintip `src/after/`. Versi after cuma satu dari banyak
kemungkinan jawaban — nggak harus persis sama.

---

## 🤔 "Gue bingung mulai dari mana?"

Kalimat yang sering muncul dan jawabannya:

> **"Emang kode yang ada if/else-nya selalu jelek?"**
> Nggak. Yang jelek itu kalau if/else-nya (1) ngurusin banyak hal sekaligus,
> (2) disalin di banyak tempat, dan (3) bikin aturan lama gampang rusak pas aturan baru
> ditambah. Satu if/else di factory buat milih objek? Itu fine.

> **"Jadi kita harus selalu pakai pattern dong?"**
> Justru sebaliknya. Project 04 ada buat ngingetin bahwa **kebanyakan pattern sama
> bahayanya dengan nggak pakai pattern sama sekali**. Kuncinya: tunggu sampai
> masalahnya benar-benar ada, baru dipasang.

> **"Terus gue harus ngapain kalau lihat kode berantakan?"**
> Tanya dulu: apa yang bikin susah diubah — cara objek dibuat? cara class
> disambungin? atau cara objek bagi-bagi tugas? Jawabannya ngarahin kamu ke project
> 03. Kalau ternyata masalahnya belum ada (baru prediksi), inget project 04.
> Kalau ragu, pakai checklist project 06.

> **"AI (ChatGPT/Copilot/Cursor) selalu nyaranin pattern, gue ikutin aja?"**
> Nggak selalu. AI sering ngasih pattern karena terlihat "pintar", bukan karena
> dibutuhkan. Project 06 ngasih kamu alat buat ngeceknya. Intinya: minta AI
> nyebutin **masalah spesifik** yang diselesaikan, bukan cuma "biar clean code".

---

## 📂 Struktur folder (biar nggak nyasar)

```
minggu09-ccdp/
├── 📄 README.md                    ← kamu di sini
├── 📄 09_Introduction_to_...md     ← slide materi
├── 🚀 run-all.sh                   ← jalanin semua project
│
├── 📁 01-class-diagram-to-code/
│   ├── README.md                   ← baca dulu
│   ├── run.sh                      ← lalu jalankan
│   ├── src/                        ← kode Java
│   └── exercise/                   ← latihan + kunci jawaban
│
├── 📁 02-checkout-strategy/
│   ├── README.md, run.sh
│   ├── src/v1/   src/v2/   src/v3/  ← tiga versi kode!
│   └── exercise/
│
├── 📁 03-three-families/
│   ├── README.md, run.sh
│   ├── src/creational/  src/structural/  src/behavioral/
│   └── exercise/
│
├── 📁 04-pattern-overkill/
│   ├── README.md, run.sh
│   ├── src/designa/   src/designb/    ← dua desain, hasil sama
│   └── exercise/
│
├── 📁 06-decision-checklist/
│   ├── README.md, run.sh
│   ├── src/checklist/
│   └── exercise/
│
└── 📁 05-library-reflection/         ← tugas kamu!
    ├── README.md, run.sh
    ├── src/before/   src/after/      ← jangan dibuka before-nya dulu
    └── exercise/
```

---

## ✅ Checkpoint sebelum lanjut ke minggu depan

Sebelum maju ke materi design pattern spesifik (Factory Method, Adapter, Observer, dll),
pastikan kamu bisa jawab ini:

- [ ] Kalau lihat UML class diagram, bisa langsung tunjuk mana association, dependency, inheritance, dan realization — lengkap dengan kode penyebabnya.
- [ ] Bisa jelasin kenapa method `total()` di versi 2 berbahaya, dan kenapa `BirthdayDiscount` di versi 3 aman.
- [ ] Bisa tentukan keluarga pattern dari gejala: "banyak `new` bertebaran" → ? / "API vendor aneh dan nggak boleh diedit" → ? / "satu method manggil banyak class" → ?
- [ ] Bisa jelasin kenapa Desain B di project 04 berlebihan **sekarang**, tapi nggak berlebihan **nanti** kalau aturan kedua benar-benar datang.
- [ ] Bisa pakai 4 pertanyaan slide 23 buat nilai apakah sebuah usulan abstraksi layak.
- [ ] Bisa tulis prompt yang bagus untuk AI: menyebut masalah nyata, perubahan yang diantisipasi, dan batasan.

---

## 📝 Catatan

- Tiap project punya `exercise/KUNCI_JAWABAN.md`. **Buka setelah mengerjakan latihan.**
- Project 05 kunci jawabannya khusus untuk dosen (ada rubrik penilaiannya).
- Kalau ada yang error pas compile, cek dulu JDK kamu: `java -version` (minimal 17).
- Semua kode sengaja ditulis **tanpa library apa pun** supaya kamu fokus ke idenya,
  bukan ke dependency-nya.
- Nama design pattern GoF resmi (Factory Method, Adapter, Observer, dll) **sengaja
  nggak disebut** di project 03. Minggu ini kita fokus ke keluarganya dulu. Nama
  spesifiknya minggu depan.

---

*Made with ☕ for Clean Code & Design Pattern, UNIKOM — Minggu 09*
