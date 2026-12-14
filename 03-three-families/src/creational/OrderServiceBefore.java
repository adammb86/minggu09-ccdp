package creational;

/**
 * MASALAH: pemilihan kanal disalin di dua method.
 * Kata kunci new tersebar, dan satu kanal baru berarti dua tempat harus diubah.
 */
public class OrderServiceBefore {

    public void confirm(String contact, String channel) {
        System.out.println("    confirm():");
        if (channel.equals("email")) {
            new EmailSender().send(contact, "Pesanan dikonfirmasi");
        } else if (channel.equals("whatsapp")) {
            new WhatsappSender().send(contact, "Pesanan dikonfirmasi");
        }
        // Kanal telegram belum ditambahkan di sini.
    }

    public void cancel(String contact, String channel) {
        System.out.println("    cancel():");
        if (channel.equals("email")) {
            new EmailSender().send(contact, "Pesanan dibatalkan");
        } else if (channel.equals("whatsapp")) {
            new WhatsappSender().send(contact, "Pesanan dibatalkan");
        }
        // Blok yang sama persis. Developer sering lupa memperbarui yang ini.
    }
}
