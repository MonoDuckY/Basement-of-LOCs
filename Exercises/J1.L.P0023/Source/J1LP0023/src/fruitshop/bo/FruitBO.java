package fruitshop.bo;

import fruitshop.entity.Fruit;
import fruitshop.entity.Item;
import java.util.ArrayList;

public final class FruitBO {

    private final ArrayList<Fruit> fruits = new ArrayList<Fruit>();

    public boolean createFruit(final String name, final double price,
            final String origin, final int quantity) {
        if (isBlank(name) || isBlank(origin) || price <= 0 || quantity <= 0) {
            return false;
        }
        int nextId = fruits.size() + 1;
        return fruits.add(new Fruit(nextId, name.trim(), price,
                origin.trim(), quantity));
    }

    public int count() {
        return fruits.size();
    }

    public boolean isEmpty() {
        return fruits.isEmpty();
    }

    public Fruit getByItemNumber(final int itemNumber) {
        if (itemNumber < 1 || itemNumber > fruits.size()) {
            return null;
        }
        return fruits.get(itemNumber - 1);
    }

    public Item sell(final Fruit fruit, final int amount) {
        if (fruit == null || !fruit.canSell(amount)) {
            return null;
        }
        fruit.sell(amount);
        return new Item(fruit, amount);
    }

    private boolean isBlank(final String value) {
        return value == null || value.trim().isEmpty();
    }
}
