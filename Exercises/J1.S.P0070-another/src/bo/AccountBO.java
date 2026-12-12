/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bo;

import entity.Account;
import utils.RegexUtils;

/**
 *
 * @author Admin
 */
public class AccountBO {

    private static final String ACCOUNT_NUMBER_REGEX = "^[0-9]{10}$";

    private static final String PASSWORD_REGEX = "^[a-zA-Z0-9]{8,31}$";

    public String checkAccountNumber(Account account) {

        if (account == null
                || !RegexUtils.matches(account.getAccountNumber(),
                        ACCOUNT_NUMBER_REGEX)) {
            return "account.invalid";
        }

        return "account.valid";
    }

    public String checkPassword(Account account) {

        if (account == null
                || !RegexUtils.matches(
                        account.getPassword(),
                        PASSWORD_REGEX)) {
            return "password.invalid";
        }

        return "password.valid";
    }
}
