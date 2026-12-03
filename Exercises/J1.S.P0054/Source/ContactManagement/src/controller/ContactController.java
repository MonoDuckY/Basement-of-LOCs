package controller;

import bo.ContactBO;
import ui.ContactUI;

public final class ContactController {

    private static final int OPTION_ADD = 1;
    private static final int OPTION_DISPLAY = 2;
    private static final int OPTION_DELETE = 3;
    private static final int OPTION_EXIT = 4;

    private final ContactBO contactBO;
    private final ContactUI contactUI;

    public ContactController(final ContactBO bo, final ContactUI ui) {
        this.contactBO = bo;
        this.contactUI = ui;
    }

    public void run() {
        boolean running = true;
        while (running) {
            int choice = contactUI.readMenuChoice();
            switch (choice) {
                case OPTION_ADD:
                    handleAdd();
                    break;
                case OPTION_DISPLAY:
                    handleDisplay();
                    break;
                case OPTION_DELETE:
                    handleDelete();
                    break;
                case OPTION_EXIT:
                    running = false;
                    break;
                default:
                    contactUI.showMessage("Invalid option.");
                    break;
            }
        }
    }

    private void handleAdd() {
        contactUI.showAddHeader();
        String name = contactUI.promptName();
        String group = contactUI.promptGroup();
        String address = contactUI.promptAddress();
        String phone = contactUI.promptPhone();
        contactBO.addContact(name, group, address, phone);
        contactUI.showMessage("Successful");
    }

    private void handleDisplay() {
        contactUI.displayAll(contactBO.getAllContacts());
    }

    private void handleDelete() {
        contactUI.showDeleteHeader();
        int id = contactUI.promptDeleteId();
        boolean deleted = contactBO.deleteContact(id);
        if (deleted) {
            contactUI.showMessage("Successful");
        } else {
            contactUI.showMessage("No found contact");
        }
    }
}
