package ui;

import bo.ContactBO;
import controller.ContactController;
import java.util.Scanner;
import utils.ValidatedInput;

public final class Main {

    private Main() {
    }

    public static void main(final String[] args) {
        Scanner scanner = new Scanner(System.in);
        ValidatedInput input = new ValidatedInput(scanner);
        ContactBO contactBO = new ContactBO();
        ContactUI contactUI = new ContactUI(input);
        ContactController controller =
                new ContactController(contactBO, contactUI);
        controller.run();
    }
}
