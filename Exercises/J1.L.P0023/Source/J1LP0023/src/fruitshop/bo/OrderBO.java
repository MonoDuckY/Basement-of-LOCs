package fruitshop.bo;

import fruitshop.entity.Item;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Set;

public final class OrderBO {

    // Hashtable is mandated by the assignment; its cost is that same-named
    // customers overwrite each other and iteration order is hash order.
    private final Hashtable<String, ArrayList<Item>> orders =
            new Hashtable<String, ArrayList<Item>>();

    public void saveOrder(final String customerName,
            final ArrayList<Item> items) {
        orders.put(customerName, items);
    }

    public boolean isEmpty() {
        return orders.isEmpty();
    }

    public Set<String> getCustomerNames() {
        return orders.keySet();
    }

    public ArrayList<Item> getItemsOf(final String customerName) {
        return orders.get(customerName);
    }
}
