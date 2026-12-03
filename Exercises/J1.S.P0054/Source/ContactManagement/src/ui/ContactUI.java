package ui;

import entity.Contact;
import java.util.List;
import utils.ValidatedInput;

public final class ContactUI {

    private static final int MENU_MIN = 1;
    private static final int MENU_MAX = 4;

    private static final String PHONE_FORMAT_HINT =
            "Please input Phone flow\n"
            + "- 1234567890\n"
            + "- 123-456-7890\n"
            + "- 123-456-7890 x1234\n"
            + "- 123-456-7890 ext1234\n"
            + "- (123)-456-7890\n"
            + "- 123.456.7890\n"
            + "- 123 456 7890";

    private static final String ROW_FORMAT =
            "%-4s %-18s %-12s %-14s %-10s %-12s %-20s%n";

    private final ValidatedInput input;

    public ContactUI(final ValidatedInput validatedInput) {
        this.input = validatedInput;
    }

    public int readMenuChoice() {
        System.out.println("========= Contact program =========");
        System.out.println("1. Add a Contact");
        System.out.println("2. Display all Contact");
        System.out.println("3. Delete a Contact");
        System.out.println("4. Exit");
        return input.readIntInRange(
                "Please choice one option: ", MENU_MIN, MENU_MAX);
    }

    public void showAddHeader() {
        System.out.println("-------- Add a Contact --------");
    }

    public String promptName() {
        return input.readNonEmpty("Enter Name: ");
    }

    public String promptGroup() {
        return input.readNonEmpty("Enter Group: ");
    }

    public String promptAddress() {
        return input.readNonEmpty("Enter Address: ");
    }

    public String promptPhone() {
        return input.readPhone("Enter Phone: ", PHONE_FORMAT_HINT);
    }

    public void showDeleteHeader() {
        System.out.println("------- Delete a Contact -------");
    }

    public int promptDeleteId() {
        return input.readPositiveInt("Enter ID: ", "ID is digit");
    }

    public void displayAll(final List<Contact> contacts) {
        System.out.println(
                "--------------------------------- Display all Contact "
                + "----------------------------");
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }
        System.out.printf(ROW_FORMAT,
                "ID", "Name", "First Name", "Last Name",
                "Group", "Address", "Phone");
        for (Contact contact : contacts) {
            System.out.printf(ROW_FORMAT,
                    contact.getContactId(),
                    contact.getFullName(),
                    contact.getFirstName(),
                    contact.getLastName(),
                    contact.getGroup(),
                    contact.getAddress(),
                    contact.getPhone());
        }
    }

    public void showMessage(final String message) {
        System.out.println(message);
    }
}
