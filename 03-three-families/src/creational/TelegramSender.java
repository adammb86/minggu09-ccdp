package creational;

/**
 * CONCRETE PRODUCT yang ditambahkan belakangan.
 * Satu-satunya file lain yang perlu tahu class ini adalah SenderFactory.
 */
public class TelegramSender implements Sender {

    @Override
    public void send(String to, String message) {
        System.out.println("      -> telegram ke " + to + ": " + message);
    }

    @Override
    public String channel() {
        return "telegram";
    }
}
