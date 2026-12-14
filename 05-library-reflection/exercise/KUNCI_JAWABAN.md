# Kunci Jawaban & Rubrik 05 — Self Reflection

> **PEGANGAN DOSEN.** Karena ini tugas yang dinilai, sebaiknya tidak dibagikan sebelum
> batas pengumpulan.
>
> Semua jawaban di bawah adalah **contoh jawaban bernilai penuh**, bukan satu-satunya
> jawaban benar. Yang dinilai adalah rantai berpikir *gejala → akar masalah → keluarga →
> putusan*, bukan kecocokan kata.

## Rubrik ringkas (total 100)

| Case | Bobot | Fokus penilaian |
| --- | --- | --- |
| 1 | 30 | Ketepatan akar masalah, bukan sekadar menunjuk kode yang "jelek" |
| 2 | 20 | Menghitung tempat yang berubah dan menjelaskan kegagalan diam-diam |
| 3 | 30 | Konsistensi putusan dengan empat pertanyaan, terutama baris 3 vs 5 |
| 4 | 20 | Prompt menyebut masalah + perubahan + batasan, dan cara review yang bisa dijalankan |

Pengurangan nilai yang umum:

- menyebut nama pattern GoF tanpa menyebut masalahnya (−5 per kejadian);
- menjawab "semua rencana di Case 3 sebaiknya dipakai" (tanda hafalan, bukan penilaian);
- menyalin versi `after` dari project ini tanpa alasan sendiri.

---

## Case 1 — Problems before patterns

Tiga bagian yang diharapkan (urutan bebas):

| No | (1) Potongan kode | (2) Akar masalah | (3) Keluarga |
| --- | --- | --- | --- |
| 1 | Blok `if (kanal.equals("email")) new EmailSender()... else if ("whatsapp") new WhatsappSender()...`, yang **blok kembarannya ada di `kembalikan()`** | Pengetahuan "kanal mana memakai class dan kontak yang mana" tersebar di dua method. Satu kanal baru = dua tempat harus diubah, dan yang terlupa tidak memunculkan error | **Creational** — yang sulit diubah adalah *cara objek dibuat* |
| 2 | `LabelRequest request = new LabelRequest(); request.setKodeItem(...); new VendorLabelClient().printLabel(request);` | Detail API pihak ketiga (bentuk payload, nama method) bocor ke logika peminjaman kita, padahal class vendor tidak bisa diedit | **Structural** — yang sulit diubah adalah *cara class disambungkan* |
| 3 | `stok.kurangi(buku); statistik.catat(buku); rekomendasi.perbarui(anggota);` | Satu method memegang seluruh daftar efek samping peminjaman. Efek samping baru = method ini diedit lagi; tidak ada yang bisa dimatikan saat test | **Behavioral** — yang sulit diubah adalah *pembagian tugas antar objek* |

**Pertanyaan tambahan — bagian yang TIDAK perlu diubah.** Jawaban yang diharapkan
menyebut salah satu dari:

- `buku.tandaiDipinjam()` — satu baris, satu tanggung jawab, tidak ada variasi. Tidak ada
  yang perlu diabstraksi.
- Aturan **denda** (`perpustakaan.Denda`) — hanya satu aturan, tanpa rencana berubah.
  Membungkusnya dengan interface justru masuk perangkap Desain B pada project 04.

Jawaban yang menyebut *keempat-empatnya harus di-refactor* kehilangan poin: inti materi
minggu ini justru kemampuan menahan diri.

**Kesalahan umum:** menulis akar masalah sebagai "methodnya terlalu panjang". Panjang
adalah gejala. Akar masalahnya adalah *satu kebutuhan tersebar di beberapa tempat* dan
*satu method memutuskan terlalu banyak hal*.

---

## Case 2 — Kanal Telegram

| Pertanyaan | Jawaban |
| --- | --- |
| Berapa tempat di kode yang harus berubah? | **Dua**: blok `if` kanal di `pinjam()` dan blok kembarannya di `kembalikan()`. (Jawaban "tiga" juga diterima jika mahasiswa menghitung penambahan `TelegramSender` sendiri sebagai satu tempat, asalkan dijelaskan.) |
| Apa yang bisa salah jika hanya satu yang diperbarui? | Peminjaman mengirim notifikasi Telegram, pengembalian **tidak mengirim apa pun**. Anggota tidak pernah tahu bukunya sudah tercatat kembali, lalu mengira masih punya tanggungan atau justru terkena denda karena merasa belum mengembalikan |
| Apakah kesalahan itu terdeteksi compiler? | **Tidak.** Kanal berupa `String`, bukan tipe. `"telegram"` yang tidak punya cabang hanya jatuh ke akhir rantai `if` dan method selesai tanpa melakukan apa-apa |
| Apakah terdeteksi test yang sudah ada? | **Tidak.** Test lama hanya menguji email dan whatsapp, dan semuanya tetap hijau. Kegagalannya diam total |
| Hubungan dengan prinsip "satu perubahan = satu tempat" | Satu permintaan bisnis ("tambah kanal Telegram") seharusnya menyentuh satu tempat. Di kode ini ia menyentuh dua, dan **tidak ada mekanisme apa pun** yang mengingatkan kalau salah satunya terlewat. Risikonya bukan sekadar kerja dua kali, melainkan kerja yang separuh selesai tanpa ketahuan |

Nilai tambah jika mahasiswa menyebut bahwa setelah diperbaiki (versi `after`), kanal baru
cukup **1 file baru + 1 baris di factory**, dan kedua method ikut benar sekaligus karena
keduanya meminta objek dari tempat yang sama.

Nilai tambah lagi jika menyebut bahwa mengganti `String kanal` dengan `enum Kanal` akan
membuat compiler ikut menjaga — perbaikan yang lebih murah daripada pattern apa pun,
dan layak disebut lebih dulu.

---

## Case 3 — Layak atau berlebihan?

| No | Rencana | Putusan | Alasan yang diharapkan |
| --- | --- | --- | --- |
| 1 | Lapisan Creational untuk kanal notifikasi | **KEEP** | Duplikasinya **sudah terjadi** di dua method (tanda "layak" nomor 2 slide 22). Bukan ramalan: bisa ditunjuk barisnya |
| 2 | Wrapper Structural untuk vendor label | **KEEP** | Perubahan **sudah dijadwalkan** semester depan (tanda "layak" nomor 1). Tanpa wrapper, pergantian vendor membedah `pinjam()`. Bonus: wrapper membuat test tidak perlu memanggil vendor sungguhan |
| 3 | Interface untuk aturan denda | **SKIP** | Satu aturan, tanpa rencana berubah → interface dengan satu implementasi tanpa alasan (tanda "berlebihan" nomor 1 dan 2). Menambahkannya nanti mudah: extract interface saat aturan kedua datang |
| 4 | Lapisan Behavioral untuk laporan harian ke banyak penerima | **SKIP** | Satu penerima, tanpa rencana bertambah. Murni "siapa tahu nanti". Catatan: ini **berbeda** dari masalah 3 di Case 1, yang punya *banyak efek samping nyata hari ini* |
| 5 | Interface untuk layanan email | **KEEP** | Implementasinya satu, tetapi **unit test adalah pemakai kedua yang sudah ada hari ini**. Tanda "layak" nomor 3: kode menjadi bisa diuji. Alasannya masalah sekarang, bukan tebakan |

**Penjelasan pembeda baris 3 vs 5** (bagian paling bernilai di Case ini):

Keduanya "interface dengan satu implementasi". Yang membedakan bukan jumlah
implementasi, melainkan **ada atau tidaknya pemakai kedua hari ini**:

- Nomor 5 punya pemakai kedua yang konkret: test. Bisa dibuktikan sekarang dengan
  mencoba menulis testnya dan gagal.
- Nomor 3 pemakai keduanya masih imajiner. Tidak ada cara membuktikannya hari ini.

Perhatikan juga pasangan nomor 4 dan Case 1 nomor 3: dua-duanya "lapisan Behavioral",
putusannya berlawanan. Pembedanya sama persis: laporan harian punya **satu** penerima,
sedangkan `pinjam()` sudah punya **tiga** efek samping yang terus bertambah.

Mahasiswa yang menjawab berdasarkan nama keluarga ("Behavioral itu bagus/buruk") pasti
salah di salah satu dari dua baris ini — dan itu justru tujuan soalnya.

---

## Case 4 — Bekerja bukan berarti dibutuhkan

**1. Kenapa prompt *"Apply the best design pattern to this code"* berisiko** (minimal 3):

1. **Tidak menyebut masalah.** AI harus menebak apa yang sakit, dan tebakan yang paling
   mudah adalah "semuanya", sehingga seluruh method dibungkus lapisan.
2. **Kata "best" menggiring ke yang paling rumit.** Jawaban paling mengesankan secara
   tekstual adalah yang memakai banyak pattern sekaligus, bukan yang paling pas.
3. **Tidak ada batasan.** Tidak ada yang melarang AI menyentuh aturan denda, mengubah
   tanda tangan `pinjam()`, atau menambah dependency baru.
4. **Hasilnya tetap berjalan.** Kode yang jalan terasa "benar" saat review, padahal
   kelebihan lapisannya baru terasa mahal berbulan-bulan kemudian — persis pesan
   judul Case ini.
5. **Tidak meminta alasan**, sehingga reviewer tidak punya bahan untuk menilai.

**2. Contoh prompt yang lebih baik:**

```
Pada method pinjam() di LayananPeminjaman, pemilihan kanal notifikasi (email/whatsapp)
terduplikasi persis di pinjam() dan kembalikan(). Minggu depan kanal Telegram
ditambahkan, dan bulan lalu kesalahan serupa pernah terjadi: kanal baru hanya
didaftarkan di satu method sehingga notifikasi pengembalian tidak pernah terkirim.

Tujuan: satu perubahan kanal cukup menyentuh satu tempat, dan kedua method ikut benar
sekaligus.

Batasan:
- tanda tangan publik pinjam(Anggota, Buku, String) tidak boleh berubah
- tanpa dependency eksternal baru
- jangan menambah abstraksi untuk bagian yang belum berubah: aturan denda hanya satu
  dan tetap satu method
- pencetakan label TIDAK termasuk dalam permintaan ini (ditangani terpisah)

Keluaran yang diminta: daftar file yang dibuat dan diubah, alasan singkat tiap class
baru, serta cara membuktikan perilaku email dan whatsapp tidak berubah.
```

Unsur wajib: **masalah nyata + bukti**, **perubahan yang diantisipasi**, **batasan**
(termasuk larangan merapikan yang tidak diminta), dan **permintaan bukti**.

**3. Cara review kode hasil AI** (contoh isi tabel):

| Langkah | Apa yang diperiksa | Kapan ditolak |
| --- | --- | --- |
| 1 | Daftar file yang dibuat/diubah, dicocokkan dengan masalah yang disebut di prompt | ada file di luar lingkup, misal aturan denda ikut dibungkus interface |
| 2 | Tiap lapisan baru diuji dengan empat pertanyaan slide 23 | pertanyaan 1 dijawab "tidak ada masalah hari ini" |
| 3 | Jejak baca: berapa file dibuka untuk menemukan satu aturan bisnis | bertambah tanpa manfaat yang sepadan (bandingkan project 04) |
| 4 | Interface dengan satu implementasi | tidak ada pemakai kedua hari ini, termasuk test |
| 5 | Class yang hanya meneruskan panggilan | tidak menambah nilai apa pun |
| 6 | Perilaku lama: keluaran sebelum vs sesudah untuk email & whatsapp | ada perbedaan yang tidak dijelaskan |
| 7 | Alasan tiap class baru | alasannya "praktik terbaik" atau "siapa tahu nanti" |

Jawaban bernilai penuh menghubungkan langkah 2 dan 4 dengan putusan Case 3 nomor 3 dan 5:
tolak yang beralasan *akan*, terima yang beralasan *sudah*.

---

## Latihan kode opsional

1. **Kanal SMS di versi `after`:** 1 file dibuat (`after/PengirimSms.java`) + 1 baris
   diubah (`after/PengirimFactory.java`). `LayananPeminjaman` tidak disentuh, dan
   `pinjam()` serta `kembalikan()` langsung mendukung SMS.

   ```java
   package after;

   import perpustakaan.Anggota;

   public class PengirimSms implements Pengirim {
       @Override
       public void kirim(Anggota anggota, String pesan) {
           System.out.println("      [sms]      -> " + anggota.getTelepon() + " : " + pesan);
       }

       @Override
       public String namaKanal() {
           return "sms";
       }
   }
   ```

2. **Efek samping "kirim laporan ke pustakawan":** satu class baru yang
   `implements PeristiwaPeminjaman`, lalu didaftarkan di `Main` dengan `.daftarkan(...)`.
   `after/LayananPeminjaman.java` **tidak berubah sama sekali** — itulah bukti yang diminta.

3. **Ganti vendor label:** buat `PencetakLabelVendorLain implements PencetakLabel` yang
   memanggil API vendor baru. Yang berubah hanya satu baris di `Main` (objek yang
   dioper ke konstruktor). Pola ini sudah dicontohkan di project 03
   (`OtherVendorLabelAdapter`).

4. **Kenapa `perpustakaan.Denda` tidak disentuh:** hanya ada satu aturan dan tidak ada
   rencana berubah. Membungkusnya akan menghasilkan interface satu implementasi,
   menambah tiga langkah baca untuk satu perkalian, dan tidak membuat satu pun perubahan
   jadi lebih mudah. Kalau aturan kedua datang, extract interface saat itu juga —
   biayanya kecil dan hanya dibayar ketika memang dibutuhkan.
