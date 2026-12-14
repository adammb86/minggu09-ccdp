package perpustakaan;

/** Pengirim konkret yang sudah ada di sistem, seperti pada slide 25. */
public class EmailSender {

    public void kirim(String tujuan, String pesan) {
        System.out.println("      [email]    -> " + tujuan + " : " + pesan);
    }
}
