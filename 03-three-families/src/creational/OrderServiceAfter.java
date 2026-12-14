package creational;

/**
 * CLIENT: tidak lagi menulis new secara langsung, ia meminta kepada creator.
 * Kanal baru cukup didaftarkan di SenderFactory, kedua method ikut benar sekaligus.
 */
public class OrderServiceAfter {

    private final SenderFactory factory;

    public OrderServiceAfter(SenderFactory factory) {
        this.factory = factory;
    }

    public void confirm(String contact, String channel) {
        System.out.println("    confirm():");
        factory.create(channel).send(contact, "Pesanan dikonfirmasi");
    }

    public void cancel(String contact, String channel) {
        System.out.println("    cancel():");
        factory.create(channel).send(contact, "Pesanan dibatalkan");
    }
}
