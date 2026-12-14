package after;

import perpustakaan.Anggota;
import perpustakaan.Buku;
import perpustakaan.Statistik;

public class PendengarStatistik implements PeristiwaPeminjaman {

    private final Statistik statistik = new Statistik();

    @Override
    public void saatDipinjam(Anggota anggota, Buku buku) {
        statistik.catat(buku);
    }

    @Override
    public String nama() {
        return "statistik";
    }
}
