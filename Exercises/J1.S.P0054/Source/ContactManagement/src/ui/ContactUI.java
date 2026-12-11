package ui;

import controller.ContactController;
import entity.Contact;
import java.util.List;
import utils.ValidatedInput;

public final class ContactUI {

    private static final int OPTION_ADD = 1;
    private static final int OPTION_DISPLAY = 2;
    private static final int OPTION_DELETE = 3;
    private static final int OPTION_EXIT = 4;

    private static final String ROW_FORMAT =
            "%-4s %-18s %-12s %-14s %-10s %-12s %-20s%n";

    private final ValidatedInput input;
    private final ContactController controller;

    public ContactUI(final ValidatedInput validatedInput,
            final ContactController contactController) {
        this.input = validatedInput;
        this.controller = contactController;
    }

    public void run() {
        boolean running = true;
        while (running) {
            int choice = readMenuChoice();
            switch (choice) {
                case OPTION_ADD:
                    handleAdd();
                    break;
                case OPTION_DISPLAY:
                    displayAll(controller.getAllContacts());
                    break;
                case OPTION_DELETE:
                    handleDelete();
                    break;
                case OPTION_EXIT:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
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

    private int readMenuChoice() {
        System.out.println("========= Contact program =========");
        System.out.println("1. Add a Contact");
        System.out.println("2. Display all Contact");
        System.out.println("3. Delete a Contact");
        System.out.println("4. Exit");
        return input.readIntInRange(
                "Please choice one option: ", OPTION_ADD, OPTION_EXIT);
    }

    private void handleAdd() {
        System.out.println("-------- Add a Contact --------");
        if (controller.addContact() != null) {
            System.out.println("Successful");
        } else {
            System.out.println("Failed to add contact.");
        }
    }

    private void handleDelete() {
        System.out.println("------- Delete a Contact -------");
        if (controller.deleteContact()) {
            System.out.println("Successful");
        } else {
            System.out.println("No found contact");
        }
    }
}
