package quicksort.utils;

import java.util.Scanner;

/**
 * Utility that reads a positive integer from the console,
 * re-prompting the user until the input is valid.
 */
public final class InputValidator {

    /** Console scanner shared by all reads. */
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Reads a positive integer, looping until the input is valid.
     *
     * @param prompt message shown before each attempt
     * @return the validated positive integer
     */
    public int readPositiveInt(final String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // invalid format - fall through and re-prompt
            }
            System.out.println("Please enter a positive integer number!");
        }
    }
}
