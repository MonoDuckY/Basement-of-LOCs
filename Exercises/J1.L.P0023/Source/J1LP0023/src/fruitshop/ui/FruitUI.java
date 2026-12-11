package fruitshop.ui;

import fruitshop.controller.ShopController;
import fruitshop.entity.Fruit;
import java.util.List;

public final class FruitUI {

    private static final String LIST_HEADER = "List of Fruit:";
    private static final String EMPTY_LIST = "No fruit has been created yet.";
    private static final String COLUMN_HEADER = "| ++ Item ++ "
            + "| ++ Fruit Name ++ | ++ Origin ++ | ++ Price ++ |";
    private static final String ROW_FORMAT = "%10d %-15s %-15s %8.0f$%n";

    private final ShopController controller;

    public FruitUI(final ShopController shop) {
        this.controller = shop;
    }

    public void createFruits() {
        controller.createFruits();
        showFruitList();
    }

    public void showFruitList() {
        List<Fruit> fruits = controller.getAllFruits();
        if (fruits.isEmpty()) {
            System.out.println(EMPTY_LIST);
            return;
        }
        System.out.println(LIST_HEADER);
        System.out.println(COLUMN_HEADER);
        int item = 1;
        for (Fruit fruit : fruits) {
            System.out.printf(ROW_FORMAT, item, fruit.getFruitName(),
                    fruit.getOrigin(), fruit.getPrice());
            item++;
        }
    }
}
