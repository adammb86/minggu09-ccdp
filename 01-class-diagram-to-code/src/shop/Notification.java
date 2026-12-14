package shop;

/**
 * Kotak khusus «abstract» (nama ditulis miring di diagram):
 * sebagian sudah berisi kode, sebagian lagi wajib diisi subclass.
 */
public abstract class Notification {

    /** Sudah berisi kode: dipakai apa adanya oleh semua subclass. */
    public void send(String message) {
        System.out.println("      [Notification.send] menyiapkan pesan: \"" + message + "\"");
        deliver(message);
    }

    /** Hanya tanda tangan: tiap subclass wajib mengisinya. */
    public abstract void deliver(String text);
}
