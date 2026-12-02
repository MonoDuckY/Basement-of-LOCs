package fruitshop.ui;

import fruitshop.controller.ShopController;
import fruitshop.utils.ValidatedInput;
import java.util.Scanner;

public final class Main {

    private Main() {
    }

    public static void main(final String[] args) {
        ValidatedInput input = new ValidatedInput(new Scanner(System.in));
        new MainMenu(new ShopController(), input).run();
    }
}
