package after;

import perpustakaan.Anggota;
import perpustakaan.EmailSender;

public class PengirimEmail implements Pengirim {

    private final EmailSender sender = new EmailSender();

    @Override
    public void kirim(Anggota anggota, String pesan) {
        sender.kirim(anggota.getEmail(), pesan);
    }

    @Override
    public String namaKanal() {
        return "email";
    }
}
