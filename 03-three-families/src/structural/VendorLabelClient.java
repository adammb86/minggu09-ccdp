package structural;

/**
 * ORIGINAL CLASS: kode pihak ketiga. Anggap file ini ada di dalam sebuah jar.
 * Kita tidak boleh mengeditnya, dan tanda tangan methodnya tidak cocok dengan kebutuhan kita.
 */
public class VendorLabelClient {

    public void printLabel(LabelRequest request) {
        System.out.println("      [VendorA] cetak label kode=" + request.getKodeItem()
                + " tujuan=" + request.getAlamat());
    }
}
