package controller;

import bo.ContactBO;
import entity.Contact;
import java.util.List;

public final class ContactController {

    private final ContactBO contactBO;

    public ContactController(final ContactBO bo) {
        this.contactBO = bo;
    }

    public boolean addContact(final String name, final String group,
            final String address, final String phone) {
        return contactBO.addContact(name, group, address, phone);
    }

    public List<Contact> getAllContacts() {
        return contactBO.getAllContacts();
    }

    public boolean deleteContact(final int id) {
        return contactBO.deleteContact(id);
    }
}
