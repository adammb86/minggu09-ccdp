package shop;

import java.util.ArrayList;
import java.util.List;

/**
 * ASSOCIATION (panah garis tegas): Cart --has 1..*--&gt; Item.
 * Penyebab panahnya ada di satu baris: field bertipe List&lt;Item&gt;.
 */
public class Cart {

    private final List<Item> items = new ArrayList<>();

    public Cart add(Item item) {
        items.add(item);
        return this;
    }

    public double subtotal() {
        double sum = 0;
        for (Item item : items) {
            sum += item.getPrice();
        }
        return sum;
    }

    public List<Item> getItems() {
        return List.copyOf(items);
    }
}
