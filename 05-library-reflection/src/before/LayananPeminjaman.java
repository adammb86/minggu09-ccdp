package before;

import perpustakaan.Anggota;
import perpustakaan.Buku;
import perpustakaan.EmailSender;
import perpustakaan.LabelRequest;
import perpustakaan.Rekomendasi;
import perpustakaan.Statistik;
import perpustakaan.Stok;
import perpustakaan.TelegramSender;
import perpustakaan.VendorLabelClient;
import perpustakaan.WhatsappSender;

/**
 * VERSI BEFORE - persis method pinjam() pada slide 25.
 *
 * Tiga bagian yang membuat perubahan di masa depan jadi sulit ditandai
 * dengan komentar MASALAH 1, MASALAH 2, dan MASALAH 3.
 */
public class LayananPeminjaman {

    private final Stok stok = new Stok();
    private final Statistik statistik = new Statistik();
    private final Rekomendasi rekomendasi = new Rekomendasi();

    public void pinjam(Anggota anggota, Buku buku, String kanal) {
        System.out.println("    pinjam(" + anggota.getNama() + ", " + buku.getKode()
                + ", kanal=" + kanal + "):");
        buku.tandaiDipinjam();

        // MASALAH 1 (Creational): pemilihan kanal + kata kunci new, dan blok yang sama
        //                         disalin ke kembalikan(). Satu kanal baru = dua tempat.
        if (kanal.equals("email")) {
            new EmailSender().kirim(anggota.getEmail(), "Buku dipinjam");
        } else if (kanal.equals("whatsapp")) {
            new WhatsappSender().kirim(anggota.getTelepon(), "Buku dipinjam");
        } else if (kanal.equals("telegram")) {
            // Kanal Telegram ditambahkan di sini saja. Lihat kembalikan():
            // blok di sana TIDAK ikut diperbarui, dan tidak ada error apa pun.
            new TelegramSender().kirim(anggota.getTelegram(), "Buku dipinjam");
        }

        // MASALAH 2 (Structural): detail API vendor bocor ke logika peminjaman kita.
        //                         Vendor berganti = method ini ikut dibedah.
        LabelRequest request = new LabelRequest();
        request.setKodeItem(buku.getKode());
        new VendorLabelClient().printLabel(request);

        // MASALAH 3 (Behavioral): satu method memanggil banyak class berurutan.
        //                         Efek samping baru = method ini diedit lagi.
        stok.kurangi(buku);
        statistik.catat(buku);
        rekomendasi.perbarui(anggota);
    }

    public void kembalikan(Anggota anggota, Buku buku, String kanal) {
        System.out.println("    kembalikan(" + anggota.getNama() + ", " + buku.getKode()
                + ", kanal=" + kanal + "):");
        buku.tandaiTersedia();

        // Blok kanal yang sama persis, tertinggal satu kanal di belakang.
        if (kanal.equals("email")) {
            new EmailSender().kirim(anggota.getEmail(), "Buku dikembalikan");
        } else if (kanal.equals("whatsapp")) {
            new WhatsappSender().kirim(anggota.getTelepon(), "Buku dikembalikan");
        }
        // tidak ada cabang telegram di sini

        stok.tambah(buku);
    }
}
