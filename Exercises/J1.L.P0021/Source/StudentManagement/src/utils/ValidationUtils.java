package utils;

import entity.Course;
import java.util.Scanner;

public final class ValidationUtils {

    private static final Scanner SCANNER = new Scanner(System.in);

    private ValidationUtils() {
    }

    public static String getNonEmptyString(final String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    public static String getOptionalString(final String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    public static String getValidName(final String prompt) {
        while (true) {
            String raw = getNonEmptyString(prompt);
            String normalized = normalizeSpaces(raw);
            if (normalized.matches("[a-zA-Z ]+")) {
                return normalized;
            }
            System.out.println(
                    "Name must contain letters and spaces only.");
        }
    }

    public static String getValidId(final String prompt) {
        while (true) {
            String raw = getNonEmptyString(prompt).toUpperCase();
            if (raw.matches("[A-Z0-9_-]+")) {
                return raw;
            }
            System.out.println(
                    "ID must contain letters, digits, '-' or '_' only.");
        }
    }

    public static int getIntInRange(final String prompt, final int min,
            final int max) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf(
                        "Please enter an integer between %d and %d.%n",
                        min, max);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }

    public static boolean getYesNo(final String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();
            if ("Y".equalsIgnoreCase(input)) {
                return true;
            }
            if ("N".equalsIgnoreCase(input)) {
                return false;
            }
            System.out.println("Please enter Y or N.");
        }
    }

    public static String getUpdateOrDelete(final String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();
            if ("U".equalsIgnoreCase(input)) {
                return "U";
            }
            if ("D".equalsIgnoreCase(input)) {
                return "D";
            }
            System.out.println("Please enter U (Update) or D (Delete).");
        }
    }

    public static Course getCourse(final String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();
            Course course = Course.fromInput(input);
            if (course != null) {
                return course;
            }
            System.out.println(
                    "Invalid course. Choose 1 (Java), 2 (.Net), or 3 (C/C++).");
        }
    }

    public static String normalizeSpaces(final String text) {
        return text.trim().replaceAll("\\s+", " ");
    }
}
