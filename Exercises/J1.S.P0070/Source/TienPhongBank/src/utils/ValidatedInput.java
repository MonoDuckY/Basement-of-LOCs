package utils;

import java.util.Scanner;
import java.util.function.Function;

public final class ValidatedInput {

    private final Scanner scanner;

    public ValidatedInput(final Scanner source) {
        this.scanner = source;
    }

    public int readIntInRange(final String prompt, final int min,
            final int max) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                int parsed = Integer.parseInt(raw);
                if (parsed >= min && parsed <= max) {
                    return parsed;
                }
                System.out.println("Must be between " + min
                        + " and " + max + ".");
            } catch (NumberFormatException ex) {
                System.out.println("Must be a whole number.");
            }
        }
    }

    public String read(final String prompt,
            final Function<String, String> checker) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            String error = checker.apply(value);
            if (error.isEmpty()) {
                return value;
            }
            System.out.println(error);
        }
    }
}
