package fruitshop.controller;

import fruitshop.bo.FruitBO;
import fruitshop.bo.OrderBO;
import fruitshop.entity.Fruit;
import fruitshop.entity.Item;
import java.util.ArrayList;
import java.util.Set;

public final class ShopController {

    private final FruitBO fruitBO = new FruitBO();
    private final OrderBO orderBO = new OrderBO();

    public boolean createFruit(final String name, final double price,
            final String origin, final int quantity) {
        return fruitBO.createFruit(name, price, origin, quantity);
    }

    public int getFruitCount() {
        return fruitBO.count();
    }

    public boolean hasFruits() {
        return !fruitBO.isEmpty();
    }

    public Fruit getFruitByItemNumber(final int itemNumber) {
        return fruitBO.getByItemNumber(itemNumber);
    }

    public Item sell(final Fruit fruit, final int amount) {
        return fruitBO.sell(fruit, amount);
    }

    public boolean saveOrder(final String customerName,
            final ArrayList<Item> items) {
        return orderBO.saveOrder(customerName, items);
    }

    public boolean hasOrders() {
        return !orderBO.isEmpty();
    }

    public Set<String> getCustomerNames() {
        return orderBO.getCustomerNames();
    }

    public ArrayList<Item> getItemsOf(final String customerName) {
        return orderBO.getItemsOf(customerName);
    }
}
