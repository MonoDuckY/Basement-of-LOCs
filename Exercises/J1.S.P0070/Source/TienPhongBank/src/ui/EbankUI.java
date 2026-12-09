package ui;

import java.util.function.Function;
import utils.ValidatedInput;

public final class EbankUI {

    public static final int OPTION_VIETNAMESE = 1;
    public static final int OPTION_ENGLISH = 2;
    public static final int OPTION_EXIT = 3;

    private final ValidatedInput input;

    public EbankUI(final ValidatedInput validatedInput) {
        this.input = validatedInput;
    }

    public int showMenuAndGetChoice() {
        System.out.println("-------Login Program-------");
        System.out.println("1. Vietnamese");
        System.out.println("2. English");
        System.out.println("3. Exit");
        return input.readIntInRange("Please choose one option: ",
                OPTION_VIETNAMESE, OPTION_EXIT);
    }

    public String readValidatedField(final String promptLabel,
            final Function<String, String> checker) {
        return input.read(promptLabel + " ", checker);
    }

    public void showCaptcha(final String label, final String captcha) {
        System.out.println(label + " " + captcha);
    }

    public void showMessage(final String message) {
        System.out.println(message);
    }
}
