package checkformat.utils;

import java.util.Scanner;
import java.util.function.Function;

/**
 * Utility that reads a value from the console and repeats the
 * prompt until a supplied checker reports no error. The checker
 * returns an empty string for a valid value, or an error message
 * that is shown to the user before asking again.
 */
public final class ValidatedInput {

    /** Console scanner shared by every read. */
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Reads a value, re-prompting until the checker accepts it.
     *
     * @param prompt  message printed before each attempt
     * @param checker returns an error message, or an empty string
     *                when the value is valid
     * @return the first value accepted by the checker
     */
    public String read(final String prompt,
            final Function<String, String> checker) {
        while (true) {
            System.out.print(prompt);
            final String value = scanner.nextLine().trim();
            final String error = checker.apply(value);
            if (error.isEmpty()) {
                return value;
            }
            System.out.println(error);
        }
    }
}
