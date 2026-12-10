package fruitshop.ui;

import fruitshop.controller.ShopController;
import fruitshop.entity.Fruit;
import fruitshop.entity.Item;
import fruitshop.utils.ValidatedInput;
import java.util.ArrayList;

public final class ShoppingUI {

    private static final String NO_FRUIT = "No fruit is available. "
            + "Please create fruit first.";
    private static final String ITEM_PROMPT = "Please choose item: ";
    private static final String QUANTITY_PROMPT = "Please input quantity: ";
    private static final String ORDER_NOW_PROMPT =
            "Do you want to order now (Y/N) ";
    private static final String NAME_PROMPT = "Input your name: ";
    private static final String OUT_OF_STOCK = "This fruit is out of stock.";
    private static final String SELECTED = "You selected: ";
    private static final String AVAILABLE = "Available: ";
    private static final String INVOICE_HEADER =
            " Product | Quantity | Price | Amount";
    private static final String INVOICE_ROW = " %-12s %8d %8.0f$ %8.0f$%n";
    private static final String TOTAL_FORMAT = "Total: %.0f$%n";

    private final ShopController controller;
    private final ValidatedInput input;
    private final FruitUI listPrinter;

    public ShoppingUI(final ShopController shop,
            final ValidatedInput reader, final FruitUI printer) {
        this.controller = shop;
        this.input = reader;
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
            int item = input.readInt(ITEM_PROMPT, 1,
                    controller.getFruitCount());
            Fruit fruit = controller.getFruitByItemNumber(item);
            System.out.println(SELECTED + fruit.getFruitName());
            shopping = addToCart(fruit, cart);
        }
        printInvoice(cart);
        String customer = input.readNonEmpty(NAME_PROMPT);
        controller.saveOrder(customer, cart);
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
        int amount = input.readInt(QUANTITY_PROMPT, 1, available);
        Item sold = controller.sell(fruit, amount);
        if (sold != null) {
            cart.add(sold);
        }
        return !input.readYesNo(ORDER_NOW_PROMPT);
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
