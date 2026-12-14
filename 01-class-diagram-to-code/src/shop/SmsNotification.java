package shop;

/**
 * INHERITANCE: SmsNotification --is a--&gt; «abstract» Notification.
 */
public class SmsNotification extends Notification {

    @Override
    public void deliver(String text) {
        System.out.println("      [SmsNotification]   kirim via SMS    -> " + text);
    }
}
