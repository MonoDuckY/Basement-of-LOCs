package fruitshop.bo;

import fruitshop.entity.Fruit;
import fruitshop.entity.Item;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class FruitBO {

    private final ArrayList<Fruit> fruits = new ArrayList<Fruit>();

    public boolean addFruit(final Fruit fruit) {
        if (fruit == null || isBlank(fruit.getFruitName())
                || isBlank(fruit.getOrigin())
                || fruit.getPrice() <= 0 || fruit.getQuantity() <= 0) {
            return false;
        }
        int nextId = fruits.size() + 1;
        fruit.setFruitId(nextId);
        fruit.setFruitName(fruit.getFruitName().trim());
        fruit.setOrigin(fruit.getOrigin().trim());
        return fruits.add(fruit);
    }

    public List<Fruit> getAllFruits() {
        return Collections.unmodifiableList(fruits);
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
