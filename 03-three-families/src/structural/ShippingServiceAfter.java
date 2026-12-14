package structural;

/**
 * CLIENT: hanya tahu LabelPrinter milik kita sendiri.
 */
public class ShippingServiceAfter {

    private final LabelPrinter printer;

    public ShippingServiceAfter(LabelPrinter printer) {
        this.printer = printer;
    }

    public void ship(String itemCode, String address) {
        printer.print(itemCode, address);
    }
}
