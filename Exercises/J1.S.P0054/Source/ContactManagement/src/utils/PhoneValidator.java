package utils;

import java.util.regex.Pattern;

public final class PhoneValidator {

    private static final Pattern PHONE_PATTERN = Pattern.compile(
            "^(\\d{10}"
            + "|\\d{3}-\\d{3}-\\d{4}"
            + "|\\d{3}-\\d{3}-\\d{4} (x|ext)\\d{4}"
            + "|\\(\\d{3}\\)-\\d{3}-\\d{4}"
            + "|\\d{3}\\.\\d{3}\\.\\d{4}"
            + "|\\d{3} \\d{3} \\d{4})$"
    );

    private PhoneValidator() {
    }

    public static boolean isValid(final String phone) {
        if (phone == null) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone.trim()).matches();
    }
}
