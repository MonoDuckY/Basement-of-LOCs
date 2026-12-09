package ui;

import bo.Ebank;
import controller.EbankController;
import java.util.Scanner;
import utils.ValidatedInput;

public final class Main {

    private Main() {
    }

    public static void main(final String[] args) {
        Scanner scanner = new Scanner(System.in);
        ValidatedInput input = new ValidatedInput(scanner);
        Ebank ebank = new Ebank();
        EbankUI ui = new EbankUI(input);
        EbankController controller = new EbankController(ebank, ui);
        controller.run();
    }
}
