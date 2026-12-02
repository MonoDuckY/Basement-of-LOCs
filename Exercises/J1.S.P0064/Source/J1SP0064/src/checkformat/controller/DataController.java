package checkformat.controller;

import checkformat.bo.CheckFormatBO;
import checkformat.entity.DataRecord;

/**
 * Controller: routes the data flow between the user interface
 * and the format-checking business logic, and assembles the
 * validated values into a DataRecord entity.
 */
public final class DataController {

    /** Applies the format-checking business rules. */
    private final CheckFormatBO checker = new CheckFormatBO();

    /**
     * Checks the format of a phone number.
     *
     * @param phone the phone number to validate
     * @return an error message, or an empty string when valid
     */
    public String checkPhone(final String phone) {
        return checker.checkPhone(phone);
    }

    /**
     * Checks the format of an email address.
     *
     * @param email the email address to validate
     * @return an error message, or an empty string when valid
     */
    public String checkEmail(final String email) {
        return checker.checkEmail(email);
    }

    /**
     * Checks the format of a date.
     *
     * @param date the date string to validate
     * @return an error message, or an empty string when valid
     */
    public String checkDate(final String date) {
        return checker.checkDate(date);
    }

    /**
     * Builds a record from the three validated values.
     *
     * @param phone the validated phone number
     * @param email the validated email address
     * @param date  the validated date
     * @return a DataRecord holding the validated data
     */
    public DataRecord createRecord(final String phone,
            final String email, final String date) {
        return new DataRecord(phone, email, date);
    }
}
