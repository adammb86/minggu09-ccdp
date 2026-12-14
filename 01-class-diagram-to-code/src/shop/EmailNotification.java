package shop;

/**
 * INHERITANCE: EmailNotification --is a--&gt; «abstract» Notification.
 */
public class EmailNotification extends Notification {

    @Override
    public void deliver(String text) {
        System.out.println("      [EmailNotification] kirim via email  -> " + text);
    }
}
