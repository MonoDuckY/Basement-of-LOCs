package ui;

import controller.EbankController;
import java.util.Scanner;
import utils.ValidatedInput;

public final class Main {

    private Main() {
    }

    public static void main(final String[] args) {
        Scanner scanner = new Scanner(System.in);
        ValidatedInput input = new ValidatedInput(scanner);
        EbankController controller = new EbankController(input);
        EbankUI ui = new EbankUI(input, controller);
        ui.run();
    }
}
