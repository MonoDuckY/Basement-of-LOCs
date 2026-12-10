package ui;

import controller.EbankController;
import entity.Account;
import entity.Language;
import utils.ValidatedInput;

public final class EbankUI {

    private static final int OPTION_VIETNAMESE = 1;
    private static final int OPTION_ENGLISH = 2;
    private static final int OPTION_EXIT = 3;

    private final ValidatedInput input;
    private final EbankController controller;

    public EbankUI(final ValidatedInput validatedInput,
            final EbankController ebankController) {
        this.input = validatedInput;
        this.controller = ebankController;
    }

    public void run() {
        boolean running = true;
        while (running) {
            int choice = showMenuAndGetChoice();
            switch (choice) {
                case OPTION_VIETNAMESE:
                    handleLogin(Language.VIETNAMESE);
                    break;
                case OPTION_ENGLISH:
                    handleLogin(Language.ENGLISH);
                    break;
                case OPTION_EXIT:
                    running = false;
                    break;
                default:
                    break;
            }
        }
    }

    private int showMenuAndGetChoice() {
        System.out.println("-------Login Program-------");
        System.out.println("1. Vietnamese");
        System.out.println("2. English");
        System.out.println("3. Exit");
        return input.readIntInRange("Please choose one option: ",
                OPTION_VIETNAMESE, OPTION_EXIT);
    }

    private void handleLogin(final Language language) {
        controller.selectLanguage(language);

        String accountNumber = input.read(
                controller.getMessage("account.prompt") + " ",
                controller::checkAccountNumber);
        String password = input.read(
                controller.getMessage("password.prompt") + " ",
                controller::checkPassword);

        Account account = controller.createAccount(accountNumber, password);

        String captcha = controller.generateCaptcha();
        System.out.println(
                controller.getMessage("captcha.label") + " " + captcha);
        input.read(
                controller.getMessage("captcha.prompt") + " ",
                captchaInput -> controller.checkCaptcha(captchaInput, captcha));

        System.out.println(controller.getMessage("login.success")
                + " (" + account.getAccountNumber() + ")");
    }
}
