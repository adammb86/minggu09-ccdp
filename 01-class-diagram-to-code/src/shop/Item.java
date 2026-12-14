package shop;

/**
 * Satu kotak di class diagram menjadi satu class: nama, atribut, lalu method.
 *
 * <pre>
 *   +----------------------+
 *   |         Item         |  &lt;- nama class
 *   +----------------------+
 *   | -price: double       |  &lt;- atribut, tanda minus = private
 *   +----------------------+
 *   | +getPrice(): double  |  &lt;- tanda plus  = public
 *   | #validate(): void    |  &lt;- tanda pagar = protected
 *   +----------------------+
 * </pre>
 */
public class Item {

    private final String name;

    // - (private): hanya bisa diakses dari dalam class Item
    private final double price;

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
        validate();
    }

    // + (public): class lain boleh memanggil
    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    // # (protected): Item dan turunannya
    protected void validate() {
        if (price < 0) {
            throw new IllegalArgumentException("Harga tidak boleh negatif: " + name);
        }
    }
}
