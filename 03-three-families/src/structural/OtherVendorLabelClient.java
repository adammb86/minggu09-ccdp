package structural;

/**
 * ORIGINAL CLASS vendor kedua, dengan tanda tangan yang berbeda lagi.
 * Inilah alasan wrapper dibuat: perubahan vendor berhenti di wrapper.
 */
public class OtherVendorLabelClient {

    public int cetak(String code, String destination, boolean express) {
        System.out.println("      [VendorB] cetak code=" + code + " dest=" + destination
                + " express=" + express);
        return 200;
    }
}
