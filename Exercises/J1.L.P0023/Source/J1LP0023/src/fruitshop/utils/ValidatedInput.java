package fruitshop.utils;

import java.util.Scanner;

public final class ValidatedInput {

    private static final String YES = "Y";
    private static final String NO = "N";

    // One Scanner for the whole program: closing or re-creating a Scanner
    // over System.in would swallow buffered input.
    private final Scanner scanner;

    public ValidatedInput(final Scanner source) {
        this.scanner = source;
    }

    public int readInt(final String prompt, final int min, final int max) {
        boolean accepted = false;
        int value = min;
        while (!accepted) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                int parsed = Integer.parseInt(raw);
                if (parsed >= min && parsed <= max) {
                    value = parsed;
                    accepted = true;
                } else {
                    System.out.println("Must be between " + min
                            + " and " + max + ".");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Must be a whole number.");
            }
        }
        return value;
    }

    public double readPositiveDouble(final String prompt) {
        boolean accepted = false;
        double value = 0;
        while (!accepted) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                double parsed = Double.parseDouble(raw);
                if (parsed > 0) {
                    value = parsed;
                    accepted = true;
                } else {
                    System.out.println("Must be greater than zero.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Must be a number.");
            }
        }
        return value;
    }

    public String readNonEmpty(final String prompt) {
        boolean accepted = false;
        String value = "";
        while (!accepted) {
            System.out.print(prompt);
            value = scanner.nextLine().trim();
            if (value.isEmpty()) {
                System.out.println("Must not be empty.");
            } else {
                accepted = true;
            }
        }
        return value;
    }

    public boolean readYesNo(final String prompt) {
        boolean answered = false;
        boolean result = false;
        while (!answered) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim().toUpperCase();
            if (raw.equals(YES)) {
                result = true;
                answered = true;
            } else if (raw.equals(NO)) {
                answered = true;
            } else {
                System.out.println("Please answer Y or N.");
            }
        }
        return result;
    }
}
