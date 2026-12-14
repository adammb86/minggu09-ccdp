package structural;

/**
 * WRAPPER: class baru di antara client dan kode asli.
 * Semua keanehan API vendor (membuat LabelRequest, memanggil setter) dikurung di sini.
 */
public class VendorLabelAdapter implements LabelPrinter {

    private final VendorLabelClient vendor = new VendorLabelClient();

    @Override
    public void print(String itemCode, String address) {
        LabelRequest request = new LabelRequest();
        request.setKodeItem(itemCode);
        request.setAlamat(address);
        vendor.printLabel(request);
    }
}
