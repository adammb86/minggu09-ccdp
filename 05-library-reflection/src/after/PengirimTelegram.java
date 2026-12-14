package after;

import perpustakaan.Anggota;
import perpustakaan.TelegramSender;

/**
 * JAWABAN CASE 2 di versi after.
 *
 * File ini ditambahkan, satu baris didaftarkan di PengirimFactory, selesai.
 * LayananPeminjaman tidak disentuh, dan pinjam() maupun kembalikan()
 * langsung mendukung Telegram sekaligus.
 */
public class PengirimTelegram implements Pengirim {

    private final TelegramSender sender = new TelegramSender();

    @Override
    public void kirim(Anggota anggota, String pesan) {
        sender.kirim(anggota.getTelegram(), pesan);
    }

    @Override
    public String namaKanal() {
        return "telegram";
    }
}
