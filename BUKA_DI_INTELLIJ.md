# 🔧 Cara Membuka Project Ini di IntelliJ IDEA

> Hanya perlu 2 menit untuk setup pertama kali.

---

## Cara yang benar: buka per folder project

**Jangan** buka folder `minggu09-ccdp` (root). Kenapa? Karena ada 6 project terpisah di
dalamnya, dan beberapa class punya nama yang sama (misal `Cart.java` dan `Item.java` ada
di project 01 dan project 02). Kalau dibuka sekaligus, IntelliJ akan error *"duplicate
class"*.

### Cara buka: 15 detik

1. Buka IntelliJ IDEA
2. Klik **File → Open** (atau dari Welcome Screen klik **Open**)
3. Pilih folder project yang mau kamu kerjakan, misalnya: `01-class-diagram-to-code`
   (atau folder mana pun yang ada `run.sh`-nya)
4. Klik **Open**

IntelliJ otomatis mendeteksi folder `src/` di dalamnya sebagai source root.
Selanjutnya tinggal cari `Main.java` di package `week01` (atau `week02`, dsb) dan klik
▶️ **Run**.

> **Kalau mau pindah project:** File → Open → pilih folder project lainnya.
> IntelliJ akan buka di window baru (atau replace, tergantung setting).

---

## Kalau IntelliJ minta set SDK

Saat pertama kali buka, kadang muncul notifikasi kuning **"Project JDK is not defined"**:

1. Klik **Configure...** di notifikasi itu
2. Di bagian **SDK**, pilih JDK 17+
3. Kalau belum ada JDK-nya, klik **Add SDK → Download JDK** → pilih versi 17 atau 21
   (vendor bebas: Oracle OpenJDK, Amazon Corretto, Eclipse Temurin)
4. Klik **OK**

Cukup sekali. Project berikutnya akan otomatis pakai SDK yang sama.

---

## Cara menjalankan Main.java

Begitu project terbuka:

1. Di panel kiri (Project tool window, shortcut `⌘1`), buka `src → week01` (atau `week02`, `week03`, dst)
2. Klik kanan **Main** → **Run 'Main.main()'**

Atau lebih cepat: buka file `Main.java` → klik tombol ▶️ hijau di sebelah kiri
`public static void main`.

---

## Kalau tombol ▶️ nggak muncul

Coba:

1. Klik kanan file `Main.java` di panel kiri
2. Pilih **Run 'Main.main()'**
3. Atau tekan `Ctrl+Shift+R` (Mac: `⇧⌘F10`)

Kalau masih nggak bisa, pakai cara terminal — buka Terminal di IntelliJ
(**View → Tool Windows → Terminal**) lalu:

```sh
./run.sh
```

Ini selalu berhasil karena nggak bergantung pada konfigurasi IntelliJ.

---

## Mau buka banyak project sekaligus?

Kalau kamu ingin keenam project terbuka bersamaan di IntelliJ:

1. Buka project pertama (misal `01-class-diagram-to-code`)
2. **File → Open Recent →** (atau **File → Open**) → pilih project kedua
3. Saat muncul dialog, pilih **New Window** (bukan "This Window")
4. Ulangi untuk project lainnya

Keenam project akan terbuka di 6 jendela terpisah, dan masing-masing bisa di-run
tanpa konflik.

Untuk memudahkan, kamu bisa buat **project group**:
- **File → Manage Projects → Save as Group** → beri nama "Minggu09"
- Lain kali: **File → Open Recent → Minggu09** → semua project terbuka sekaligus

---

## Shortcut keyboard yang sering dipakai

| Aksi | Mac | Windows/Linux |
|---|---|---|
| Lompat ke definisi class | `⌘` + klik nama class | `Ctrl` + klik |
| Cari file | `⇧⌘O` | `Ctrl+Shift+N` |
| Cari class | `⌘O` | `Ctrl+N` |
| Run file yang sedang dibuka | `⇧⌘F10` | `Ctrl+Shift+F10` |
| Format kode | `⌥⌘L` | `Ctrl+Alt+L` |
| Comment/uncomment | `⌘/` | `Ctrl+/` |
| Cari semua pemakaian class/method | `⌥F7` | `Alt+F7` |

---

## Kenapa project ini nggak pakai Maven/Gradle?

Sengaja. Tujuannya agar kamu fokus ke **ide design pattern-nya**, bukan ke konfigurasi
build tool. Semua project cuma butuh `javac` dan `java`.

Kalau nanti mau menambahkan dependency atau bikin project yang lebih besar, kamu
bisa convert ke Maven/Gradle kapan saja — tapi itu di luar scope materi minggu ini.

---

## Troubleshooting

| Masalah | Kemungkinan penyebab | Solusi |
|---|---|---|
| **"Cannot resolve symbol"** di semua import | SDK belum diset | File → Project Structure → Project → pilih JDK 17+ |
| **"Duplicate class"** warning/error | Kamu membuka root folder `minggu09-ccdp`, bukan subfolder projectnya | Tutup project (File → Close Project), lalu Open ulang dengan memilih folder project yang spesifik (misal `02-checkout-strategy`) |
| **"package X does not exist"** | File .java nggak ada di folder yang sesuai package-nya | Pastikan struktur foldernya match: file `package shop;` harus di `src/shop/` |
| **"Could not find or load main class weekXX.Main"** | Folder `out/` mungkin rusak | Hapus folder `out/`, lalu run ulang |
| **Tombol Run abu-abu** | IntelliJ belum mengenali file sebagai runnable | Klik kanan file → Run, atau buat Run Configuration manual (lihat langkah di atas) |
