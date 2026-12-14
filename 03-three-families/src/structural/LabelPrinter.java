package structural;

/**
 * INTERFACE: bentuk yang kita sepakati sendiri, sederhana dan sesuai kebutuhan kita.
 * Client bergantung pada interface ini, bukan pada class vendor mana pun.
 */
public interface LabelPrinter {

    void print(String itemCode, String address);
}
