package creational;

/** CONCRETE PRODUCT. */
public class WhatsappSender implements Sender {

    @Override
    public void send(String to, String message) {
        System.out.println("      -> whatsapp ke " + to + ": " + message);
    }

    @Override
    public String channel() {
        return "whatsapp";
    }
}
