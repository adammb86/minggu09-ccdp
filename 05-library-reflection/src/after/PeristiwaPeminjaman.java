package after;

import perpustakaan.Anggota;
import perpustakaan.Buku;

/**
 * INTERFACE (Behavioral): aturan yang diikuti setiap efek samping peminjaman.
 */
public interface PeristiwaPeminjaman {

    void saatDipinjam(Anggota anggota, Buku buku);

    String nama();
}
