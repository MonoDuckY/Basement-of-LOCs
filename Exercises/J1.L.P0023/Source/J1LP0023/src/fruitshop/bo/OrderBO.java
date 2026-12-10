package fruitshop.bo;

import fruitshop.entity.Item;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.Set;

public final class OrderBO {

    // Hashtable is mandated by the assignment; its cost is that same-named
    // customers overwrite each other and iteration order is hash order.
    private final Hashtable<String, ArrayList<Item>> orders =
            new Hashtable<String, ArrayList<Item>>();

    public boolean saveOrder(final String customerName,
            final ArrayList<Item> items) {
        if (customerName == null || customerName.trim().isEmpty()
                || items == null || items.isEmpty()) {
            return false;
        }
        orders.put(customerName.trim(), new ArrayList<Item>(items));
        return true;
    }

    public boolean isEmpty() {
        return orders.isEmpty();
    }

    public Set<String> getCustomerNames() {
        return Collections.unmodifiableSet(orders.keySet());
    }

    public ArrayList<Item> getItemsOf(final String customerName) {
        if (customerName == null || !orders.containsKey(customerName)) {
            return null;
        }
        return new ArrayList<Item>(orders.get(customerName));
    }
}
