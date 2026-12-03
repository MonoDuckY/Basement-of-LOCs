package entity;

public final class Contact {

    private final int contactId;
    private String fullName;
    private String firstName;
    private String lastName;
    private String group;
    private String address;
    private String phone;

    public Contact(final int id, final String name, final String contactGroup,
            final String contactAddress, final String phoneNumber) {
        this.contactId = id;
        this.group = contactGroup;
        this.address = contactAddress;
        this.phone = phoneNumber;
        setFullName(name);
    }

    public int getContactId() {
        return contactId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(final String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name must not be empty.");
        }
        this.fullName = name.trim();
        deriveNameParts();
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(final String contactGroup) {
        this.group = contactGroup;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(final String contactAddress) {
        this.address = contactAddress;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(final String phoneNumber) {
        this.phone = phoneNumber;
    }

    private void deriveNameParts() {
        int firstSpace = fullName.indexOf(' ');
        if (firstSpace < 0) {
            this.firstName = fullName;
            this.lastName = "";
        } else {
            this.firstName = fullName.substring(0, firstSpace);
            this.lastName = fullName.substring(firstSpace + 1).trim();
        }
    }
}
