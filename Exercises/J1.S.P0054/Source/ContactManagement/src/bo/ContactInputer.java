package bo;

import entity.Contact;
import utils.ValidatedInput;

public final class ContactInputer {

    private static final String PHONE_FORMAT_HINT =
            "Please input Phone flow\n"
            + "- 1234567890\n"
            + "- 123-456-7890\n"
            + "- 123-456-7890 x1234\n"
            + "- 123-456-7890 ext1234\n"
            + "- (123)-456-7890\n"
            + "- 123.456.7890\n"
            + "- 123 456 7890";

    private final ValidatedInput input;

    public ContactInputer(final ValidatedInput validatedInput) {
        this.input = validatedInput;
    }

    public Contact inputContact() {
        Contact contact = new Contact();
        contact.setFullName(input.readNonEmpty("Enter Name: "));
        contact.setGroup(input.readNonEmpty("Enter Group: "));
        contact.setAddress(input.readNonEmpty("Enter Address: "));
        contact.setPhone(input.readPhone("Enter Phone: ", PHONE_FORMAT_HINT));
        return contact;
    }

    public int inputContactId() {
        return input.readPositiveInt(
                "Enter ID: ", "ID is digit", "ID must be greater than 0.");
    }
}
