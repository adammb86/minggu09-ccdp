# Kunci Jawaban 02 — Strategy

> Untuk dosen dan pemeriksaan mandiri **setelah** latihan dikerjakan.

## Latihan 1: diskon pelajar di dua versi

Aturan: potong 12%, maksimal potongan Rp20.000.

### Di `v2` (satu cabang baru di method yang sama)

```java
} else if (type.equals("STUDENT")) {
    return sub - Math.min(sub * 0.12, 20_000);
}
```

### Di `v3` (satu file baru, `src/v3/StudentDiscount.java`)

```java
package v3;

public class StudentDiscount implements DiscountStrategy {

    @Override
    public double apply(double subtotal) {
        return subtotal - Math.min(subtotal * 0.12, 20_000);
    }

    @Override
    public String name() {
        return "Pelajar 12% (maks Rp20.000)";
    }
}
```

### Tabel perbandingan

| | v2 (if/else) | v3 (Strategy) |
| --- | --- | --- |
| Jumlah file yang **dibuat** | 0 | 1 (`StudentDiscount.java`) |
| Jumlah file lama yang **diubah** | 1 (`v2/CheckoutService.java`) | 0 |
| Jumlah baris lama yang tersentuh | 3 baris disisipkan di tengah method yang sudah berisi 4 cabang lain | 0 |
| Diskon lain yang berisiko rusak | semua (MEMBER, FLASH, NEW_USER berada di method yang sama) | tidak ada |
| Bisakah diuji tanpa `Cart`? | tidak — `total()` menuntut objek `Cart` | ya — `new StudentDiscount().apply(100_000)` |

**Catatan penilaian.** Yang penting bukan angkanya, melainkan kesadaran bahwa di v2
*jumlah file yang dibuat = 0* justru terdengar bagus, padahal itulah masalahnya:
tidak ada yang bertambah, yang ada hanya method bersama yang makin panjang.

## Latihan 2: aturan yang butuh data tambahan

Aturan: gratis ongkir Rp15.000, hanya jika subtotal di atas Rp300.000.

**1. Apakah `apply(double subtotal)` masih cukup?**
Untuk aturan ini, **masih cukup** — syaratnya hanya bergantung pada subtotal:

```java
public double apply(double subtotal) {
    return subtotal > 300_000 ? subtotal - 15_000 : subtotal;
}
```

Pertanyaan ini sengaja menjebak: banyak mahasiswa langsung mengubah interface padahal
belum perlu. Yang **tidak** cukup adalah aturan seperti "diskon 10% khusus pembelian
≥ 3 item" atau "gratis ongkir untuk wilayah Jabodetabek".

**2. Pilihan desain jika data lain memang dibutuhkan:**

| Pilihan | Konsekuensi |
| --- | --- |
| A. Ubah tanda tangan jadi `apply(Cart cart)` | Semua implementasi lama harus diubah (compiler menunjukkan semuanya, jadi tidak ada yang terlewat). Tetapi semua diskon kini bergantung pada `Cart`, termasuk yang hanya butuh angka. Unit test jadi butuh `Cart` lagi — manfaat "bisa diuji dengan satu angka" hilang. |
| B. Tambah parameter kedua: `apply(double subtotal, Cart cart)` | Sama-sama mengubah semua implementasi, dan sebagian parameter akan diabaikan. Tanda khas desain yang mulai kabur. |
| C. Objek konteks: `apply(DiscountContext ctx)` dengan `ctx.subtotal()`, `ctx.itemCount()`, `ctx.region()` | Penambahan data berikutnya tidak lagi mengubah interface, cukup menambah method di `DiscountContext`. Harganya: satu class baru dan satu lapisan lagi untuk dibaca. |
| D. Biarkan `apply(double)`, taruh aturan berbasis item di tempat lain | Paling murah hari ini, tetapi aturan diskon jadi tersebar di dua tempat — justru masalah yang tadi diperbaiki. |

**Jawaban yang diharapkan:** untuk satu aturan yang butuh data tambahan, pilihan A
sudah memadai dan dibimbing compiler. Pilihan C baru layak jika sudah ada **dua atau
lebih** aturan yang butuh data berbeda-beda — persis logika project 04.

**3.** Konsekuensi untuk class lama: pada pilihan A dan B, keempat diskon lama **wajib**
ikut diubah. Perhatikan bahwa ini tidak sama dengan masalah di v2: perubahannya terjadi
**sekali** saat kontrak berubah, bukan **setiap kali** aturan baru ditambahkan, dan
compiler memastikan tidak ada yang terlewat (bandingkan dengan salah ketik `"MEMBR"`
yang lolos diam-diam).

## Latihan 3: siapa yang memilih strategy?

**1. Di mana `String` → `DiscountStrategy` diterjemahkan?**
Di tepi aplikasi (controller, config, atau sebuah `DiscountFactory`), bukan di dalam
`CheckoutService`.

**2. Bukankah `if/else` kembali muncul? Apa bedanya dengan v2?**

| | `if/else` di v2 | `if/else` di factory |
| --- | --- | --- |
| Isi tiap cabang | rumus perhitungan harga | satu `new` |
| Jumlah tempat | satu method yang juga dipakai semua logika lain | satu class yang kerjanya memang itu |
| Saat aturan berubah (misal member jadi 15%) | method ini ikut dibedah | **tidak tersentuh** — yang berubah `MemberDiscount` |
| Saat aturan baru datang | cabang baru + risiko ke cabang lama | satu baris pendaftaran |
| Bisa diuji | harus lewat `Cart` dan `total()` | cukup `assert factory.create("MEMBER") instanceof MemberDiscount` |

Intinya: yang hilang bukan percabangannya, melainkan **percampuran antara memilih dan
menghitung**.

**3. Keluarga pattern:** **Creational** — lihat project 03 bagian `src/creational`.

## Latihan 4: kapan v1 lebih baik dari v3?

Contoh skenario yang sah:

> Aplikasi kasir internal untuk kantin karyawan. Harga tetap, tidak ada program diskon,
> dan kebijakan perusahaan melarang diskon. Sistem dipakai 3 tahun tanpa satu pun
> permintaan diskon.

Penilaian dengan empat pertanyaan slide 23:

| Pertanyaan | Jawaban |
| --- | --- |
| 1 Masalah apa yang diselesaikan `DiscountStrategy` hari ini? | Tidak ada. Tidak ada aturan diskon sama sekali |
| 2 Perubahan spesifik mana yang jadi lebih mudah? | Tidak ada yang direncanakan |
| 3 Apakah versi lebih sederhana cukup? | Ya — `return cart.subtotal()` |
| 4 Seberapa sulit menambah lapisan ini nanti? | Mudah: saat diskon pertama datang, extract interface |

**Putusan: pakai v1.** Memasang `DiscountStrategy` di sini menghasilkan interface dengan
satu implementasi (`NoDiscount`) yang tidak menyelesaikan apa pun — persis Desain B di
project 04.

Jawaban yang **ditolak**: "v1 lebih baik karena lebih cepat/lebih sedikit objek".
Alasan performa bukan intinya; intinya adalah tidak adanya masalah yang dipecahkan.
