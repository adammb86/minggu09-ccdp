package after;

import perpustakaan.Anggota;
import perpustakaan.Buku;
import perpustakaan.Stok;

public class PendengarStok implements PeristiwaPeminjaman {

    private final Stok stok = new Stok();

    @Override
    public void saatDipinjam(Anggota anggota, Buku buku) {
        stok.kurangi(buku);
    }

    @Override
    public String nama() {
        return "stok";
    }
}
