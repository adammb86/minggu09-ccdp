package perpustakaan;

public class Buku {

    private final String kode;
    private final String judul;
    private boolean dipinjam;

    public Buku(String kode, String judul) {
        this.kode = kode;
        this.judul = judul;
    }

    public String getKode() {
        return kode;
    }

    public String getJudul() {
        return judul;
    }

    public boolean isDipinjam() {
        return dipinjam;
    }

    public void tandaiDipinjam() {
        dipinjam = true;
    }

    public void tandaiTersedia() {
        dipinjam = false;
    }
}
