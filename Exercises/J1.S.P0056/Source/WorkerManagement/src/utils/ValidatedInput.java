package utils;

import java.util.Scanner;

public final class ValidatedInput {

    private static final Scanner SCANNER = new Scanner(System.in);

    private ValidatedInput() {
    }

    public static String getNonEmptyString(final String prompt,
            final String errorMessage) {
        while (true) {
            System.out.print(prompt);
            String line = readLineOrThrow().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println(errorMessage);
        }
    }

    public static int getIntInRange(final String prompt, final int min,
            final int max, final String errorMessage) {
        while (true) {
            System.out.print(prompt);
            String line = readLineOrThrow().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // Retry on invalid integer input.
            }
            System.out.println(errorMessage);
        }
    }

    public static double getPositiveDouble(final String prompt,
            final String errorMessage) {
        while (true) {
            System.out.print(prompt);
            String line = readLineOrThrow().trim();
            try {
                double value = Double.parseDouble(line);
                if (Double.isFinite(value) && value > 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // Retry on invalid number input.
            }
            System.out.println(errorMessage);
        }
    }

    private static String readLineOrThrow() {
        if (!SCANNER.hasNextLine()) {
            throw new IllegalStateException("Input stream closed.");
        }
        return SCANNER.nextLine();
    }
}
