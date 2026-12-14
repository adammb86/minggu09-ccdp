package after;

import perpustakaan.Anggota;
import perpustakaan.Buku;
import perpustakaan.Stok;

import java.util.ArrayList;
import java.util.List;

/**
 * VERSI AFTER - tiga masalah diperbaiki dengan tiga keluarga pattern yang berbeda.
 *
 * <pre>
 *   LayananPeminjaman ---> PengirimFactory ---creates---> «interface» Pengirim
 *                     ---> «interface» PencetakLabel  &lt;|.. PencetakLabelVendor
 *                     ---> «interface» PeristiwaPeminjaman (banyak)
 * </pre>
 *
 * Yang TIDAK diubah: aturan denda. Hanya ada satu aturan dan tidak ada rencana
 * berubah, jadi ia tetap satu method biasa (lihat perpustakaan.Denda).
 */
public class LayananPeminjaman {

    private final PengirimFactory pengirimFactory;
    private final PencetakLabel pencetakLabel;
    private final List<PeristiwaPeminjaman> pendengar = new ArrayList<>();
    private final Stok stok = new Stok();

    public LayananPeminjaman(PengirimFactory pengirimFactory, PencetakLabel pencetakLabel) {
        this.pengirimFactory = pengirimFactory;
        this.pencetakLabel = pencetakLabel;
    }

    public LayananPeminjaman daftarkan(PeristiwaPeminjaman listener) {
        pendengar.add(listener);
        return this;
    }

    public void pinjam(Anggota anggota, Buku buku, String kanal) {
        System.out.println("    pinjam(" + anggota.getNama() + ", " + buku.getKode()
                + ", kanal=" + kanal + "):");
        buku.tandaiDipinjam();
        pengirimFactory.buat(kanal).kirim(anggota, "Buku dipinjam");
        pencetakLabel.cetak(buku.getKode());
        for (PeristiwaPeminjaman listener : pendengar) {
            listener.saatDipinjam(anggota, buku);
        }
    }

    public void kembalikan(Anggota anggota, Buku buku, String kanal) {
        System.out.println("    kembalikan(" + anggota.getNama() + ", " + buku.getKode()
                + ", kanal=" + kanal + "):");
        buku.tandaiTersedia();
        pengirimFactory.buat(kanal).kirim(anggota, "Buku dikembalikan");
        stok.tambah(buku);
    }

    public String pendengarTerdaftar() {
        return pendengar.stream().map(PeristiwaPeminjaman::nama)
                .reduce((a, b) -> a + ", " + b).orElse("-");
    }
}
