package creational;

/**
 * CREATOR: satu-satunya tempat yang memutuskan cara objek dibuat.
 *
 * Perhatikan: if/else di sini tidak sama dengan if/else di CheckoutService v2.
 * Yang ini hanya MEMILIH OBJEK, bukan BERISI LOGIKA BISNIS, dan hanya ada di satu tempat.
 */
public class SenderFactory {

    public Sender create(String channel) {
        return switch (channel) {
            case "email" -> new EmailSender();
            case "whatsapp" -> new WhatsappSender();
            case "telegram" -> new TelegramSender();
            default -> throw new IllegalArgumentException("Kanal tidak dikenal: " + channel);
        };
    }
}
