package checkformat.ui;

import checkformat.controller.DataController;
import checkformat.entity.DataRecord;
import checkformat.utils.ValidatedInput;

/**
 * Console user interface of the data-format checking program
 * (J1.S.P0064). Prompts for a phone number, an email and a date,
 * re-asking whenever a value is invalid, then displays the result.
 */
public final class CheckFormatUI {

    /** Banner shown when the program starts. */
    private static final String HEADER = "====== Validate Program ======";

    /** Reads and re-validates console input. */
    private final ValidatedInput input = new ValidatedInput();

    /** Routes data between the interface and the business logic. */
    private final DataController controller = new DataController();

    /**
     * Runs the flow: read the three values, then display them.
     */
    public void run() {
        System.out.println(HEADER);
        final String phone =
                input.read("Phone number: ", controller::checkPhone);
        final String email =
                input.read("Email: ", controller::checkEmail);
        final String date =
                input.read("Date: ", controller::checkDate);
        final DataRecord record =
                controller.createRecord(phone, email, date);
        System.out.println(record);
    }
}
