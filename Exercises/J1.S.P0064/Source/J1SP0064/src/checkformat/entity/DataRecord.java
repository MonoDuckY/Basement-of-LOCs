package checkformat.entity;

/**
 * Entity that holds the three values validated by the program:
 * a phone number, an email address and a date.
 */
public final class DataRecord {

    /** The validated phone number. */
    private final String phoneNumber;

    /** The validated email address. */
    private final String emailAddress;

    /** The validated date. */
    private final String issueDate;

    public DataRecord(String phoneNumber, String emailAddress, String issueDate) {
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
        this.issueDate = issueDate;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public String getIssueDate() {
        return issueDate;
    }

    @Override
    public String toString() {
        return "DataRecord{" + "phoneNumber=" + phoneNumber + ", emailAddress=" + emailAddress + ", issueDate=" + issueDate + '}';
    }
    
    
}
