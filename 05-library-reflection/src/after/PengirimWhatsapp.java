package after;

import perpustakaan.Anggota;
import perpustakaan.WhatsappSender;

public class PengirimWhatsapp implements Pengirim {

    private final WhatsappSender sender = new WhatsappSender();

    @Override
    public void kirim(Anggota anggota, String pesan) {
        sender.kirim(anggota.getTelepon(), pesan);
    }

    @Override
    public String namaKanal() {
        return "whatsapp";
    }
}
