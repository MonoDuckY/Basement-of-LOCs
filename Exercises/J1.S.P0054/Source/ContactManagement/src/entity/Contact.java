package entity;

public final class Contact {

    private int contactId;
    private String fullName;
    private String firstName;
    private String lastName;
    private String group;
    private String address;
    private String phone;

    public Contact() {
    }

    public Contact(final int id, final String name, final String contactGroup,
            final String contactAddress, final String phoneNumber) {
        this.contactId = id;
        setFullName(name);
        setGroup(contactGroup);
        setAddress(contactAddress);
        setPhone(phoneNumber);
    }

    public int getContactId() {
        return contactId;
    }

    public void setContactId(final int id) {
        this.contactId = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(final String name) {
        this.fullName = requireNonBlank(name, "Full name")
                .replaceAll("\\s+", " ");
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
        this.group = requireNonBlank(contactGroup, "Group");
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(final String contactAddress) {
        this.address = requireNonBlank(contactAddress, "Address");
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(final String phoneNumber) {
        this.phone = requireNonBlank(phoneNumber, "Phone");
    }

    private String requireNonBlank(final String value, final String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    fieldName + " must not be empty.");
        }
        return value.trim();
    }

    private void deriveNameParts() {
        int firstSpace = fullName.indexOf(' ');
        if (firstSpace < 0) {
            this.firstName = fullName;
            this.lastName = "";
        } else {
            this.firstName = fullName.substring(0, firstSpace);
            this.lastName = fullName.substring(firstSpace + 1);
        }
    }
}
