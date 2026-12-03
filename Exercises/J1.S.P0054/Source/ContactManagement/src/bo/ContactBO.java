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

    public boolean addContact(final List<Contact> list, final Contact contact) {
        if (list == null || contact == null) {
            return false;
        }
        if (!PhoneValidator.isValid(contact.getPhone())) {
            return false;
        }
        return list.add(contact);
    }

    public Contact addContact(final String name, final String group,
            final String address, final String phone) {
        if (!PhoneValidator.isValid(phone)) {
            throw new IllegalArgumentException("Invalid phone format: "
                    + phone);
        }
        int nextId = lastId + 1;
        Contact created = new Contact(nextId, name, group, address,
                phone.trim());
        addContact(contacts, created);
        lastId = nextId;
        return created;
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

    public boolean deleteContact(final List<Contact> list,
            final Contact contact) {
        if (list == null || contact == null) {
            return false;
        }
        Iterator<Contact> iterator = list.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getContactId() == contact.getContactId()) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    public boolean deleteContact(final int id) {
        Contact target = findById(id);
        return deleteContact(contacts, target);
    }
}
