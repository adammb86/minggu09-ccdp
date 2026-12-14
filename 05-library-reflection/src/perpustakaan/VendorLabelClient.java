package perpustakaan;

/** Kode pihak ketiga. Anggap berada di dalam jar dan tidak bisa diedit. */
public class VendorLabelClient {

    public void printLabel(LabelRequest request) {
        System.out.println("      [vendor]   cetak label untuk kode " + request.getKodeItem());
    }
}
