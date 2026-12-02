package fruitshop.entity;

public final class Item {

    private final Fruit fruit;
    private final int quantity;

    public Item(final Fruit product, final int amount) {
        this.fruit = product;
        this.quantity = amount;
    }

    public Fruit getFruit() {
        return fruit;
    }

    public String getFruitName() {
        return fruit.getFruitName();
    }

    public double getPrice() {
        return fruit.getPrice();
    }

    public int getQuantity() {
        return quantity;
    }

    public double getAmount() {
        return fruit.getPrice() * quantity;
    }
}
