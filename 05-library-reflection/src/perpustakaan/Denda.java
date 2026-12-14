package perpustakaan;

/**
 * SENGAJA TETAP SATU METHOD.
 *
 * Aturan denda hanya satu dan tidak ada rencana berubah (lihat Case 3 nomor 3).
 * Jadi di versi "after" pun class ini tidak dibungkus interface apa pun.
 * Tidak semua bagian kode harus menjadi pattern.
 */
public class Denda {

    public double hitung(int hariTerlambat) {
        return hariTerlambat * 1_000.0;
    }
}
