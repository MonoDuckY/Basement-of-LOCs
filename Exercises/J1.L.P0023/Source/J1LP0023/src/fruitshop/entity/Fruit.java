package fruitshop.entity;

public final class Fruit {

    private final int fruitId;
    private final String fruitName;
    private final double price;
    private final String origin;

    // The only mutable field. Stock changes exclusively through sell() so
    // the "never negative, never oversold" invariant cannot be bypassed.
    private int quantity;

    public Fruit(final int id, final String name, final double cost,
            final String from, final int stock) {
        this.fruitId = id;
        this.fruitName = name;
        this.price = cost;
        this.origin = from;
        this.quantity = stock;
    }

    public int getFruitId() {
        return fruitId;
    }

    public String getFruitName() {
        return fruitName;
    }

    public double getPrice() {
        return price;
    }

    public String getOrigin() {
        return origin;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean canSell(final int amount) {
        return amount > 0 && amount <= quantity;
    }

    public void sell(final int amount) {
        if (!canSell(amount)) {
            throw new IllegalStateException(
                    "Cannot sell " + amount + " of " + fruitName);
        }
        quantity -= amount;
    }
}
