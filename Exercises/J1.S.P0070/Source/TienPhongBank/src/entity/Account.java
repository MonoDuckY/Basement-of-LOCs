package entity;

public final class Account {

    private final String accountNumber;
    private final String password;

    public Account(final String accNumber, final String pwd) {
        this.accountNumber = accNumber;
        this.password = pwd;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getPassword() {
        return password;
    }
}
