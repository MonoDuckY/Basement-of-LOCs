package ui;

import controller.EbankController;
import entity.Locate;
import java.util.Scanner;

public class EbankView {

    private final EbankController controller;

    private final Scanner scanner;

    public EbankView(EbankController controller) {

        this.controller = controller;

        scanner = new Scanner(System.in);
    }

    // Display main menu
    public void run() {

        controller.setLocate(Locate.ENGLISH);

        while (true) {

            System.out.println("\n"
                    + controller.getMessage("menu.title"));

            System.out.println(
                    controller.getMessage("menu.vietnamese"));

            System.out.println(
                    controller.getMessage("menu.english"));

            System.out.println(
                    controller.getMessage("menu.exit"));

            System.out.print(
                    controller.getMessage("menu.choose") + " ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":

                    controller.setLocate(Locate.VIETNAMESE);

                    performLogin();

                    break;

                case "2":

                    controller.setLocate(Locate.ENGLISH);

                    performLogin();

                    break;

                case "3":

                    System.out.println(
                            controller.getMessage("menu.goodbye"));

                    return;

                default:

                    System.out.println(
                            controller.getMessage("menu.invalid"));

            }
        }
    }

    // Perform login
    private void performLogin() {

        System.out.println("\n"
                + controller.getMessage("login.title"));

        // Check account number
        while (true) {

            System.out.print(
                    controller.getMessage("account.input") + " ");

            String accountNumber = scanner.nextLine();

            String result = controller.checkAccountNumber(accountNumber);

            System.out.println(result);

            if (result.equals(
                    controller.getMessage("account.valid"))) {

                break;
            }
        }

        // Check password
        while (true) {

            System.out.print(
                    controller.getMessage("password.input") + " ");

            String password = scanner.nextLine();

            String result = controller.checkPassword(password);

            System.out.println(result);

            if (result.equals(
                    controller.getMessage("password.valid"))) {

                break;
            }
        }

        // Generate captcha
        String captcha = controller.generateCaptcha();

        System.out.println(
                controller.getMessage("captcha.display")
                + " " + captcha);

        // Input captcha
        System.out.print(
                controller.getMessage("captcha.input") + " ");

        String captchaInput = scanner.nextLine();

        // Check captcha
        String result = controller.checkCaptcha(
                captchaInput,
                captcha
        );

        System.out.println(result);

        if (result.equals(
                controller.getMessage("captcha.valid"))) {

            System.out.println(
                    controller.getMessage("login.success"));

        } else {

            System.out.println(
                    controller.getMessage("login.failure"));
        }
    }
}
