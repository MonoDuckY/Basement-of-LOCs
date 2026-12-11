package fruitshop.ui;

import fruitshop.controller.ShopController;
import fruitshop.entity.Fruit;
import fruitshop.entity.Item;
import java.util.ArrayList;

public final class ShoppingUI {

    private static final String NO_FRUIT = "No fruit is available. "
            + "Please create fruit first.";
    private static final String OUT_OF_STOCK = "This fruit is out of stock.";
    private static final String SELECTED = "You selected: ";
    private static final String AVAILABLE = "Available: ";
    private static final String INVOICE_HEADER =
            " Product | Quantity | Price | Amount";
    private static final String INVOICE_ROW = " %-12s %8d %8.0f$ %8.0f$%n";
    private static final String TOTAL_FORMAT = "Total: %.0f$%n";

    private final ShopController controller;
    private final FruitUI listPrinter;

    public ShoppingUI(final ShopController shop, final FruitUI printer) {
        this.controller = shop;
        this.listPrinter = printer;
    }

    public void shop() {
        if (!controller.hasFruits()) {
            System.out.println(NO_FRUIT);
            return;
        }
        ArrayList<Item> cart = new ArrayList<Item>();
        boolean shopping = true;
        while (shopping) {
            listPrinter.showFruitList();
            Fruit fruit = controller.selectFruitForShopping();
            System.out.println(SELECTED + fruit.getFruitName());
            shopping = addToCart(fruit, cart);
        }
        printInvoice(cart);
        controller.checkout(cart);
    }

    // True keeps the buyer shopping. Stock is deducted here, at add-to-cart
    // time, so a fruit that sells out mid-session can no longer be ordered.
    private boolean addToCart(final Fruit fruit,
            final ArrayList<Item> cart) {
        int available = fruit.getQuantity();
        if (available < 1) {
            System.out.println(OUT_OF_STOCK);
            return true;
        }
        System.out.println(AVAILABLE + available);
        Item sold = controller.purchaseFruit(fruit);
        if (sold != null) {
            cart.add(sold);
        }
        return !controller.confirmOrderNow();
    }

    private void printInvoice(final ArrayList<Item> cart) {
        System.out.println(INVOICE_HEADER);
        double total = 0;
        for (Item item : cart) {
            System.out.printf(INVOICE_ROW, item.getFruitName(),
                    item.getQuantity(), item.getPrice(), item.getAmount());
            total += item.getAmount();
        }
        System.out.printf(TOTAL_FORMAT, total);
    }
}
