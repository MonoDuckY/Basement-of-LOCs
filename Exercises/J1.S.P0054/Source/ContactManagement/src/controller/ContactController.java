package controller;

import bo.ContactBO;
import bo.ContactInputer;
import entity.Contact;
import java.util.List;
import utils.ValidatedInput;

public final class ContactController {

    private final ContactBO contactBO;
    private final ContactInputer contactInputer;

    public ContactController(final ValidatedInput validatedInput) {
        this.contactBO = new ContactBO();
        this.contactInputer = new ContactInputer(validatedInput);
    }

    public Contact addContact() {
        Contact contact = contactInputer.inputContact();
        if (contactBO.addContact(contact)) {
            return contact;
        }
        return null;
    }

    public List<Contact> getAllContacts() {
        return contactBO.getAllContacts();
    }

    public boolean deleteContact() {
        int id = contactInputer.inputContactId();
        return contactBO.deleteContact(id);
    }
}
