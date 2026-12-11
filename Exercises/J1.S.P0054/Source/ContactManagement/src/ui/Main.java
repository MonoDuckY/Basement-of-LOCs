package ui;

import controller.ContactController;
import java.util.Scanner;
import utils.ValidatedInput;

public final class Main {

    private Main() {
    }

    public static void main(final String[] args) {
        Scanner scanner = new Scanner(System.in);
        ValidatedInput input = new ValidatedInput(scanner);
        ContactController controller = new ContactController(input);
        ContactUI contactUI = new ContactUI(input, controller);
        contactUI.run();
    }
}
