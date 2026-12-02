package fruitshop.ui;

import fruitshop.controller.ShopController;
import fruitshop.entity.Fruit;
import fruitshop.utils.ValidatedInput;

public final class FruitUI {

    private static final String NAME_PROMPT = "Input Fruit name: ";
    private static final String PRICE_PROMPT = "Input Fruit price: ";
    private static final String QUANTITY_PROMPT = "Input Fruit quantity: ";
    private static final String ORIGIN_PROMPT = "Input Fruit origin: ";
    private static final String CONTINUE_PROMPT =
            "Do you want to continue (Y/N)? ";
    private static final String LIST_HEADER = "List of Fruit:";
    private static final String EMPTY_LIST = "No fruit has been created yet.";
    private static final String COLUMN_HEADER = "| ++ Item ++ "
            + "| ++ Fruit Name ++ | ++ Origin ++ | ++ Price ++ |";
    private static final String ROW_FORMAT = "%10d %-15s %-15s %8.0f$%n";
    private static final int MAX_STOCK = 1000;

    private final ShopController controller;
    private final ValidatedInput input;

    public FruitUI(final ShopController shop, final ValidatedInput reader) {
        this.controller = shop;
        this.input = reader;
    }

    public void createFruits() {
        boolean creating = true;
        while (creating) {
            String name = input.readNonEmpty(NAME_PROMPT);
            double price = input.readPositiveDouble(PRICE_PROMPT);
            int quantity = input.readInt(QUANTITY_PROMPT, 1, MAX_STOCK);
            String origin = input.readNonEmpty(ORIGIN_PROMPT);
            controller.createFruit(name, price, origin, quantity);
            creating = input.readYesNo(CONTINUE_PROMPT);
        }
        showFruitList();
    }

    public void showFruitList() {
        if (!controller.hasFruits()) {
            System.out.println(EMPTY_LIST);
            return;
        }
        System.out.println(LIST_HEADER);
        System.out.println(COLUMN_HEADER);
        int total = controller.getFruitCount();
        for (int item = 1; item <= total; item++) {
            Fruit fruit = controller.getFruitByItemNumber(item);
            System.out.printf(ROW_FORMAT, item, fruit.getFruitName(),
                    fruit.getOrigin(), fruit.getPrice());
        }
    }
}
