package after;

/**
 * CREATOR (Creational): satu-satunya tempat yang tahu nama class tiap kanal.
 * Inilah "satu tempat" yang dimaksud prinsip satu perubahan = satu tempat.
 */
public class PengirimFactory {

    public Pengirim buat(String kanal) {
        return switch (kanal) {
            case "email" -> new PengirimEmail();
            case "whatsapp" -> new PengirimWhatsapp();
            case "telegram" -> new PengirimTelegram();
            default -> throw new IllegalArgumentException("Kanal tidak dikenal: " + kanal);
        };
    }
}
