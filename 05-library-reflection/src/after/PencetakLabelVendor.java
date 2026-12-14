package after;

import perpustakaan.LabelRequest;
import perpustakaan.VendorLabelClient;

/**
 * WRAPPER (Structural): semua keanehan API vendor dikurung di file ini.
 * Saat vendor diganti semester depan, hanya file ini yang berubah.
 */
public class PencetakLabelVendor implements PencetakLabel {

    private final VendorLabelClient vendor = new VendorLabelClient();

    @Override
    public void cetak(String kodeItem) {
        LabelRequest request = new LabelRequest();
        request.setKodeItem(kodeItem);
        vendor.printLabel(request);
    }
}
