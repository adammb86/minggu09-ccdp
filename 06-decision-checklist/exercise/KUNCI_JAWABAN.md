# Kunci Jawaban 06 — Menilai usulan abstraksi

> Untuk dosen dan pemeriksaan mandiri **setelah** latihan dikerjakan.
> Latihan 1 pada project ini memang dirancang agar programnya **ketahuan cacat**.

## Latihan 1: prediksi dulu, jalankan kemudian

Kode yang ditambahkan di `src/Main.java`:

```java
new Proposal("Interface Repository untuk akses database",
        "satu implementasi MySQL, tetapi test butuh versi in-memory")
        .placesAffected(1)
        .implementations(1)
        .neededForTesting(true),

new Proposal("AbstractBaseService yang diwarisi semua service",
        "agar rapi, belum ada perilaku bersama")
        .placesAffected(1)
        .implementations(5)
        .justInCase(true)
        .onlyForwardsCalls(true)
```

Hasil program:

| No | Rencana | Prediksi yang benar | Hasil program |
| --- | --- | --- | --- |
| 6 | Interface `Repository` | KEEP | **KEEP** |
| 7 | `AbstractBaseService` | SKIP | **SKIP** |

Alasan yang dicetak:

- **Nomor 6 KEEP** — `(+) kode menjadi lebih mudah diuji setelah lapisan ini ada`.
  Sama polanya dengan Case 3 nomor 5: implementasinya satu, tetapi **unit test adalah
  pemakai kedua yang sudah ada hari ini**, bukan ramalan.
- **Nomor 7 SKIP** — tiga tanda sekaligus: tidak ada masalah hari ini, alasannya "biar
  rapi", dan class-nya hanya meneruskan panggilan. Jumlah subclass yang banyak **tidak**
  membenarkan apa pun: inheritance tanpa perilaku bersama hanyalah kotak kosong.

### "Jika prediksi dan hasil berbeda, siapa yang salah?"

Ini bagian terpenting dari latihan, dan jawabannya: **program ini yang lebih sering salah.**
Jalankan nomor 7, lalu baca jawaban nomor 1 dan 3 yang dicetak:

```
1. Tidak ada. Hanya satu tempat, satu implementasi.      <- padahal implementations = 5
3. Tidak. Versi sederhana justru yang sedang bermasalah. <- padahal putusannya SKIP
```

Dua cacat nyata di `PatternChecklist`:

1. Kalimat jawaban nomor 1 ditulis dengan asumsi `implementations <= 1`, padahal cabang
   itu juga dipakai ketika implementasinya banyak.
2. Jawaban nomor 3 bergantung pada variabel `singleImplNoReason`, yang bernilai `false`
   begitu implementasinya lebih dari satu — sehingga program menjawab "versi sederhana
   sedang bermasalah" untuk usulan yang justru ia tolak.

Perbaikan minimal pada `PatternChecklist.evaluate()`:

```java
} else {
    verdict.answer("1. Tidak ada. Tidak ada duplikasi, tidak ada kebutuhan testing, "
            + "dan tidak ada perubahan yang sudah pasti.");
    verdict.skipBecause("tidak ada masalah yang diselesaikan hari ini");
}
...
// pertanyaan 3
if (!keep) {
    verdict.answer("3. Cukup. Satu class atau satu method biasa sudah memadai.");
    if (singleImplNoReason) {
        verdict.skipBecause("interface dengan satu implementasi tanpa alasan yang jelas");
    }
} else {
    verdict.answer("3. Tidak. Versi sederhana justru yang sedang bermasalah.");
}
```

Pelajaran yang ingin ditanamkan: **checklist adalah alat bantu berpikir, bukan hakim.**
Kalau alasan mahasiswa kuat tetapi program menjawab lain, yang diperbaiki adalah
programnya — persis seperti yang harus dilakukan terhadap rekomendasi AI.

## Latihan 2: aturan yang belum ditangani

Contoh jawaban untuk kasus **regulasi** (dua file yang diubah):

`Proposal.java`:

```java
/** Lapisan ini diwajibkan aturan eksternal (audit, regulasi, kontrak klien). */
private boolean requiredByRegulation;

public Proposal requiredByRegulation(boolean value) {
    this.requiredByRegulation = value;
    return this;
}

public boolean requiredByRegulation() {
    return requiredByRegulation;
}
```

`PatternChecklist.java`:

```java
boolean keep = (duplicated
        || p.changeAlreadyHappenedOrCertain()
        || p.neededForTesting()
        || p.requiredByRegulation())
        && !p.onlyForwardsCalls();
...
if (p.requiredByRegulation()) {
    verdict.keepBecause("diwajibkan aturan eksternal, bukan preferensi desain");
}
```

Kriteria penilaian:

1. Field baru berisi **fakta yang bisa diperiksa**, bukan opini ("menurut saya lebih rapi"
   tidak memenuhi syarat).
2. Mahasiswa menjelaskan apakah faktanya menjadi alasan *keep*, alasan *skip*, atau hanya
   catatan — dan kenapa.
3. Untuk pilihan ketiga ("membuat kode lebih sulit dibaca pemula padahal masalahnya
   nyata"), jawaban terbaik **tidak** menjadikannya alasan `SKIP`, melainkan catatan
   konsekuensi: masalah nyata tetap harus diselesaikan, tetapi timnya perlu dokumentasi
   dan penamaan yang lebih jelas. Ini sejalan dengan *cost* "Learn" pada slide 21.

## Latihan 3: lima rencana versi mahasiswa

Dinilai per baris, bukan dari putusannya:

| Aspek | Nilai penuh jika |
| --- | --- |
| Fakta | angka `placesAffected` dan `implementations` berasal dari kode nyata, bukan karangan |
| Putusan | konsisten dengan fakta yang ditulis sendiri |
| Kolom "Setuju?" | ada minimal satu baris di mana mahasiswa **tidak setuju** dengan program dan bisa menjelaskan alasannya |

Baris yang paling sering muncul dan jawaban yang diharapkan:

- *"Interface untuk satu-satunya service, dibuat karena ikut tutorial"* → SKIP.
- *"Factory untuk koneksi database"* → KEEP jika konfigurasinya dipakai di banyak tempat;
  SKIP jika hanya dipanggil sekali saat startup.
- *"Abstract class untuk semua controller"* → hampir selalu SKIP, kecuali ada perilaku
  bersama yang nyata (bukan sekadar field yang sama).

## Latihan 4: prompt review

> Prompt buruk: *"Refactor class ini supaya lebih clean code dan pakai design pattern."*

Contoh prompt yang baik:

```
Pada class OrderService, method selesaikan() memanggil lima class efek samping secara
berurutan, dan daftarnya bertambah rata-rata satu per minggu selama dua bulan terakhir.
Masalah hari ini: (1) setiap penambahan mengedit method yang sama, (2) efek samping
tidak bisa dimatikan saat unit test, sehingga test menyentuh layanan email sungguhan.

Tujuan: menambah efek samping baru tanpa mengubah OrderService, dan bisa menjalankan
test hanya dengan sebagian efek samping.

Batasan:
- tanda tangan publik selesaikan(Order) tidak boleh berubah
- tanpa dependency baru
- urutan invoice -> email struk harus tetap terjaga, tolong jelaskan bagaimana urutan dijamin
- jangan menambah abstraksi untuk bagian yang tidak disebut di atas
  (perhitungan pajak tetap satu method, aturannya hanya satu)

Keluaran yang diminta: daftar file yang dibuat/diubah, alasan tiap class baru, dan
cara memastikan perilaku lama tidak berubah.
```

Unsur yang harus ada (masing-masing bernilai):

1. **Masalah nyata beserta buktinya** — bukan "kodenya jelek", tetapi "bertambah satu
   per minggu selama dua bulan" dan "test menyentuh layanan sungguhan".
2. **Tujuan yang bisa diperiksa** — "tanpa mengubah OrderService" bisa diverifikasi.
3. **Batasan**, termasuk larangan menambah abstraksi di bagian yang tidak bermasalah.
4. **Permintaan bukti**, supaya hasilnya bisa direview, bukan hanya dipercaya.

**Bagian hasil AI yang ditolak lebih dulu:**

1. Interface atau abstract class untuk bagian yang **tidak disebut** dalam prompt —
   tanda klasik AI "merapikan" hal yang tidak diminta.
2. Class yang hanya meneruskan panggilan (`ServiceImpl` yang isinya satu baris
   `return delegate.x()`).
3. Perubahan tanda tangan publik, karena melanggar batasan yang sudah dinyatakan.
4. Factory/registry untuk sesuatu yang hanya punya satu varian.

Urutan penolakan ini bukan selera: ia mengikuti tiga tanda "berlebihan" pada slide 22.
