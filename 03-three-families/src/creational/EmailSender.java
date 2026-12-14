package creational;

/** CONCRETE PRODUCT. */
public class EmailSender implements Sender {

    @Override
    public void send(String to, String message) {
        System.out.println("      -> email ke " + to + ": " + message);
    }

    @Override
    public String channel() {
        return "email";
    }
}
