package behavioral;

/**
 * MASALAH: satu class memanggil banyak class lain secara berurutan.
 * Siapa pun yang menambah efek samping harus mengedit method ini,
 * dan urutan pemanggilan hanya ada di kepala penulis aslinya.
 */
public class CheckoutServiceBefore {

    public void checkout(String orderId) {
        System.out.println("    checkout(" + orderId + "):");
        System.out.println("      [stok] kurangi stok untuk " + orderId);
        System.out.println("      [statistik] catat transaksi " + orderId);
        System.out.println("      [rekomendasi] perbarui saran produk dari " + orderId);
        // Tambah satu efek samping lagi? Edit method ini.
        // Mau mematikan statistik saat testing? Tidak bisa.
    }
}
