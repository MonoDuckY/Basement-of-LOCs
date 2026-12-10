package utils;

import java.util.Scanner;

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

    public int readPositiveInt(final String prompt,
            final String notNumberMsg, final String nonPositiveMsg) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                int parsed = Integer.parseInt(raw);
                if (parsed > 0) {
                    return parsed;
                }
                System.out.println(nonPositiveMsg);
            } catch (NumberFormatException ex) {
                System.out.println(notNumberMsg);
            }
        }
    }

    public String readNonEmpty(final String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Must not be empty.");
        }
    }

    public String readPhone(final String prompt, final String formatHint) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (PhoneValidator.isValid(value)) {
                return value;
            }
            System.out.println(formatHint);
        }
    }
}
