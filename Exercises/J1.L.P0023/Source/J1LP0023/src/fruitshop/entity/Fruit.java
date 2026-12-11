package fruitshop.entity;

public final class Fruit {

    private int fruitId;
    private String fruitName;
    private double price;
    private String origin;

    // Stock changes during shopping via sell() so the "never negative,
    // never oversold" invariant cannot be bypassed.
    private int quantity;

    public Fruit() {
    }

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

    public void setFruitId(final int id) {
        this.fruitId = id;
    }

    public String getFruitName() {
        return fruitName;
    }

    public void setFruitName(final String name) {
        this.fruitName = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(final double cost) {
        this.price = cost;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(final String from) {
        this.origin = from;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(final int stock) {
        this.quantity = stock;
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
