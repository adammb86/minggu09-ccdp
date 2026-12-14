package structural;

/**
 * MASALAH: client memanggil langsung API pihak ketiga.
 * Detail vendor (LabelRequest, setter, nama method) bocor ke logika pengiriman kita.
 */
public class ShippingServiceBefore {

    public void ship(String itemCode, String address) {
        LabelRequest request = new LabelRequest();
        request.setKodeItem(itemCode);
        request.setAlamat(address);
        new VendorLabelClient().printLabel(request);
    }
}
