package perpustakaan;

public class Stok {

    public void kurangi(Buku buku) {
        System.out.println("      [stok]     kurangi stok " + buku.getKode());
    }

    public void tambah(Buku buku) {
        System.out.println("      [stok]     tambah stok " + buku.getKode());
    }
}
