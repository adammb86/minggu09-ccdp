package after;

import perpustakaan.Anggota;
import perpustakaan.Buku;
import perpustakaan.Rekomendasi;

public class PendengarRekomendasi implements PeristiwaPeminjaman {

    private final Rekomendasi rekomendasi = new Rekomendasi();

    @Override
    public void saatDipinjam(Anggota anggota, Buku buku) {
        rekomendasi.perbarui(anggota);
    }

    @Override
    public String nama() {
        return "rekomendasi";
    }
}
