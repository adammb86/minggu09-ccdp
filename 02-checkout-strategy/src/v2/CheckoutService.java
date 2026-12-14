package v2;

import shop.Cart;

/**
 * VERSI 2 (slide 12) - marketing minta diskon member, flash sale, lalu user baru.
 *
 * Setiap diskon baru berarti mengedit method yang sama:
 *   1. total() menjadi satu-satunya tempat yang dibergantungi semua diskon
 *   2. satu salah ketik bisa merusak diskon yang tadinya sudah benar
 *   3. tidak ada aturan yang bisa diuji sendiri, dan satu tim mengedit baris yang sama
 */
public class CheckoutService {

    public double total(Cart cart, String type) {
        double sub = cart.subtotal();
        if (type.equals("MEMBER")) {
            return sub * 0.90;
        } else if (type.equals("FLASH")) {
            return sub * 0.80;
        } else if (type.equals("NEW_USER")) {
            return sub - 5000;
        }
        return sub;
    }

    /**
     * Versi yang "diedit tergesa-gesa" saat menambah diskon ulang tahun.
     * Perhatikan: hanya satu huruf yang salah ("MEMBR"), tidak ada error compile,
     * tidak ada exception. Diskon member hanya diam-diam berhenti bekerja.
     */
    public double totalSetelahEditTergesa(Cart cart, String type) {
        double sub = cart.subtotal();
        if (type.equals("MEMBR")) {          // <-- salah ketik, dulunya "MEMBER"
            return sub * 0.90;
        } else if (type.equals("FLASH")) {
            return sub * 0.80;
        } else if (type.equals("NEW_USER")) {
            return sub - 5000;
        } else if (type.equals("BIRTHDAY")) { // diskon baru yang sedang ditambahkan
            return sub * 0.85;
        }
        return sub;
    }
}
