package structural;

/**
 * Vendor berganti? Yang berubah hanya file ini.
 * ShippingService tidak tahu, tidak peduli, dan tidak perlu di-compile ulang isinya.
 */
public class OtherVendorLabelAdapter implements LabelPrinter {

    private final OtherVendorLabelClient vendor = new OtherVendorLabelClient();

    @Override
    public void print(String itemCode, String address) {
        int status = vendor.cetak(itemCode, address, false);
        if (status != 200) {
            throw new IllegalStateException("Vendor B gagal, status " + status);
        }
    }
}
