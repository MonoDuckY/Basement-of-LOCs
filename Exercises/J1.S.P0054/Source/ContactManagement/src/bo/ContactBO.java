package bo;

import entity.Contact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import utils.PhoneValidator;

public final class ContactBO {

    private final List<Contact> contacts;
    private int lastId;

    public ContactBO() {
        this.contacts = new ArrayList<Contact>();
        this.lastId = 0;
    }

    public boolean addContact(final String name, final String group,
            final String address, final String phone) {
        if (isBlank(name) || isBlank(group) || isBlank(address)) {
            return false;
        }
        if (!PhoneValidator.isValid(phone)) {
            return false;
        }
        int nextId = lastId + 1;
        Contact created = new Contact(nextId, name, group, address,
                phone.trim());
        if (contacts.add(created)) {
            lastId = nextId;
            return true;
        }
        return false;
    }

    public List<Contact> getAllContacts() {
        return Collections.unmodifiableList(contacts);
    }

    public Contact findById(final int id) {
        for (Contact contact : contacts) {
            if (contact.getContactId() == id) {
                return contact;
            }
        }
        return null;
    }

    public boolean deleteContact(final int id) {
        Iterator<Contact> iterator = contacts.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getContactId() == id) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    private boolean isBlank(final String value) {
        return value == null || value.trim().isEmpty();
    }
}
