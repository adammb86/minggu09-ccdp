package perpustakaan;

public class Anggota {

    private final String nama;
    private final String email;
    private final String telepon;
    private final String telegram;

    public Anggota(String nama, String email, String telepon, String telegram) {
        this.nama = nama;
        this.email = email;
        this.telepon = telepon;
        this.telegram = telegram;
    }

    public String getNama() {
        return nama;
    }

    public String getEmail() {
        return email;
    }

    public String getTelepon() {
        return telepon;
    }

    public String getTelegram() {
        return telegram;
    }
}
