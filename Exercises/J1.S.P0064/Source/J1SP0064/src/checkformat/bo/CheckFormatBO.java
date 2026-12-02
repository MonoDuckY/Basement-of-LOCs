package checkformat.bo;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Business logic: validates the format of a phone number, an
 * email address and a date, as required by assignment J1.S.P0064.
 * Each check returns an error message, or an empty string when the
 * supplied value is correct.
 */
public final class CheckFormatBO {

    /** A phone number must contain exactly this many digits. */
    private static final int PHONE_LENGTH = 10;

    /** Regular expression matching a string of one or more digits. */
    private static final String DIGITS_REGEX = "\\d+";

    /** Regular expression matching a standard email address. */
    private static final String EMAIL_REGEX =
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    /** The only date pattern accepted by the program. */
    private static final String DATE_PATTERN = "dd/MM/yyyy";

    /**
     * Checks the format of a phone number.
     *
     * @param phone the phone number to validate
     * @return an error message, or an empty string when valid
     */
    public String checkPhone(final String phone) {
        if (!phone.matches(DIGITS_REGEX)) {
            return "Phone number must be number";
        }
        if (phone.length() != PHONE_LENGTH) {
            return "Phone number must be 10 digits";
        }
        return "";
    }

    /**
     * Checks the format of an email address.
     *
     * @param email the email address to validate
     * @return an error message, or an empty string when valid
     */
    public String checkEmail(final String email) {
        if (!email.matches(EMAIL_REGEX)) {
            return "Email must be correct format";
        }
        return "";
    }

    /**
     * Checks the format of a date against the dd/MM/yyyy pattern.
     * The whole input must be consumed, so trailing text such as
     * "1/3/5/33/" is rejected; lenient parsing is disabled, so an
     * impossible date such as "31/02/2001" is rejected as well.
     *
     * @param date the date string to validate
     * @return an error message, or an empty string when valid
     */
    public String checkDate(final String date) {
        final SimpleDateFormat formatter =
                new SimpleDateFormat(DATE_PATTERN);
        formatter.setLenient(false);
        final ParsePosition pos = new ParsePosition(0);
        final Date parsed = formatter.parse(date, pos);
        if (parsed == null || pos.getIndex() != date.length()) {
            return "Date to correct format(dd/MM/yyyy)";
        }
        return "";
    }
}
