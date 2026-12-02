package fruitshop.bo;

import fruitshop.entity.Fruit;
import java.util.ArrayList;

public final class FruitBO {

    private final ArrayList<Fruit> fruits = new ArrayList<Fruit>();

    public void createFruit(final String name, final double price,
            final String origin, final int quantity) {
        int nextId = fruits.size() + 1;
        fruits.add(new Fruit(nextId, name, price, origin, quantity));
    }

    public int count() {
        return fruits.size();
    }

    public boolean isEmpty() {
        return fruits.isEmpty();
    }

    public Fruit getByItemNumber(final int itemNumber) {
        return fruits.get(itemNumber - 1);
    }
}
