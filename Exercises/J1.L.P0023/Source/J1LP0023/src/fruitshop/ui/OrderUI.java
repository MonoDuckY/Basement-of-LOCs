package fruitshop.ui;

import fruitshop.controller.ShopController;
import fruitshop.entity.Item;
import java.util.ArrayList;

public final class OrderUI {

    private static final String NO_ORDER = "No order has been placed yet.";
    private static final String CUSTOMER_PREFIX = "Customer: ";
    private static final String ORDER_HEADER =
            " Product | Quantity | Price | Amount";
    private static final String ORDER_ROW = " %d. %-12s %8d %8.0f$ %8.0f$%n";
    private static final String TOTAL_FORMAT = "Total: %.0f$%n";

    private final ShopController controller;

    public OrderUI(final ShopController shop) {
        this.controller = shop;
    }

    public void showOrders() {
        if (!controller.hasOrders()) {
            System.out.println(NO_ORDER);
            return;
        }
        for (String customer : controller.getCustomerNames()) {
            System.out.println(CUSTOMER_PREFIX + customer);
            System.out.println(ORDER_HEADER);
            printRows(controller.getItemsOf(customer));
        }
    }

    private void printRows(final ArrayList<Item> items) {
        double total = 0;
        int row = 1;
        for (Item item : items) {
            System.out.printf(ORDER_ROW, row, item.getFruitName(),
                    item.getQuantity(), item.getPrice(), item.getAmount());
            total += item.getAmount();
            row++;
        }
        System.out.printf(TOTAL_FORMAT, total);
        System.out.println();
    }
}
