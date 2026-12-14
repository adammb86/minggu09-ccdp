package creational;

/** PRODUCT: yang dilihat dan dipakai client. Client tidak tahu class konkretnya. */
public interface Sender {

    void send(String to, String message);

    String channel();
}
