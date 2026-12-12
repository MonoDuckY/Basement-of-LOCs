package bo;

import entity.Contact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import utils.PhoneValidator;

public final class ContactBO {

    private final List<Contact> contacts;
    private int lastId;

    public ContactBO() {
        this.contacts = new ArrayList<Contact>();
        this.lastId = 0;
    }

    public boolean addContact(final Contact contact) {
        if (contact == null
                || isBlank(contact.getFullName())
                || isBlank(contact.getGroup())
                || isBlank(contact.getAddress())
                || !PhoneValidator.isValid(contact.getPhone())) {
            return false;
        }
        int nextId = lastId + 1;
        contact.setContactId(nextId);
        if (contacts.add(contact)) {
            lastId = nextId;
            return true;
        }
        return false;
    }

    public List<Contact> getAllContacts() {
        return Collections.unmodifiableList(contacts);
    }

    public boolean deleteContact(final int id) {
        int index = searchById(id);
        if (index != -1) {
            contacts.remove(index);
            return true;
        }
        return false;
    }

    private int searchById(final int id) {
        for (int index = 0; index < contacts.size(); index++) {
            if (contacts.get(index).getContactId() == id) {
                return index;
            }
        }
        return -1;
    }

    private boolean isBlank(final String value) {
        return value == null || value.trim().isEmpty();
    }
}
