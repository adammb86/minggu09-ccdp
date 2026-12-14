package billing;

/** Tagihan sederhana. Dipakai kedua desain. */
public class Bill {

    private final String id;
    private final double amount;

    public Bill(String id, double amount) {
        this.id = id;
        this.amount = amount;
    }

    public String id() {
        return id;
    }

    public double amount() {
        return amount;
    }
}
