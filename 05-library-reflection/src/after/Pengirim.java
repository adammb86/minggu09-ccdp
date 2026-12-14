package after;

import perpustakaan.Anggota;

/**
 * PRODUCT (Creational): satu kontrak untuk semua kanal.
 *
 * Perhatikan parameternya Anggota, bukan String tujuan. Dengan begitu
 * "kanal mana memakai kontak yang mana" juga berhenti terduplikasi.
 */
public interface Pengirim {

    void kirim(Anggota anggota, String pesan);

    String namaKanal();
}
