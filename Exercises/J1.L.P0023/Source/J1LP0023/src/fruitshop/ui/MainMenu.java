package fruitshop.ui;

import fruitshop.controller.ShopController;
import fruitshop.utils.ValidatedInput;

public final class MainMenu {

    private static final String TITLE = "FRUIT SHOP SYSTEM";
    private static final int CREATE_FRUIT = 1;
    private static final int VIEW_ORDERS = 2;
    private static final int SHOPPING = 3;
    private static final int EXIT = 4;
    private static final String CHOICE_PROMPT = "Please choose: ";
    private static final String HINT = "(Please choose 1 to create product, "
            + "2 to view order, 3 for shopping, 4 to Exit program).";

    private final ValidatedInput input;
    private final FruitUI fruitUI;
    private final ShoppingUI shoppingUI;
    private final OrderUI orderUI;

    public MainMenu(final ShopController shop, final ValidatedInput reader) {
        this.input = reader;
        this.fruitUI = new FruitUI(shop, reader);
        this.shoppingUI = new ShoppingUI(shop, reader, fruitUI);
        this.orderUI = new OrderUI(shop);
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = input.readInt(CHOICE_PROMPT, CREATE_FRUIT, EXIT);
            if (choice == CREATE_FRUIT) {
                fruitUI.createFruits();
            } else if (choice == VIEW_ORDERS) {
                orderUI.showOrders();
            } else if (choice == SHOPPING) {
                shoppingUI.shop();
            } else if (choice == EXIT) {
                running = false;
            }
        }
    }

    private void printMenu() {
        System.out.println(TITLE);
        System.out.println("1. Create Fruit");
        System.out.println("2. View orders");
        System.out.println("3. Shopping (for buyer)");
        System.out.println("4. Exit");
        System.out.println(HINT);
    }
}
