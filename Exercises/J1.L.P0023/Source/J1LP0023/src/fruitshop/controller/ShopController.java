package fruitshop.controller;

import fruitshop.bo.FruitBO;
import fruitshop.bo.FruitInputer;
import fruitshop.bo.OrderBO;
import fruitshop.entity.Fruit;
import fruitshop.entity.Item;
import fruitshop.utils.ValidatedInput;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public final class ShopController {

    private final FruitBO fruitBO;
    private final OrderBO orderBO;
    private final FruitInputer fruitInputer;

    public ShopController(final ValidatedInput validatedInput) {
        this.fruitBO = new FruitBO();
        this.orderBO = new OrderBO();
        this.fruitInputer = new FruitInputer(validatedInput);
    }

    public List<Fruit> createFruits() {
        List<Fruit> created = new ArrayList<Fruit>();
        boolean creating = true;
        while (creating) {
            Fruit fruit = fruitInputer.inputFruit();
            if (fruitBO.addFruit(fruit)) {
                created.add(fruit);
            }
            creating = fruitInputer.askContinueCreating();
        }
        return created;
    }

    public List<Fruit> getAllFruits() {
        return fruitBO.getAllFruits();
    }

    public boolean hasFruits() {
        return !fruitBO.isEmpty();
    }

    public Fruit selectFruitForShopping() {
        int itemNumber = fruitInputer.inputItemChoice(fruitBO.count());
        return fruitBO.getByItemNumber(itemNumber);
    }

    public Item purchaseFruit(final Fruit fruit) {
        int amount = fruitInputer.inputOrderQuantity(fruit.getQuantity());
        return fruitBO.sell(fruit, amount);
    }

    public boolean confirmOrderNow() {
        return fruitInputer.askOrderNow();
    }

    public boolean checkout(final ArrayList<Item> cart) {
        String customerName = fruitInputer.inputCustomerName();
        return orderBO.saveOrder(customerName, cart);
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
