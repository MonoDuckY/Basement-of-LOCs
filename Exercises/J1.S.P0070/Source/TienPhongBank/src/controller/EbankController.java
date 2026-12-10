package controller;

import bo.Ebank;
import entity.Account;
import entity.Language;

public final class EbankController {

    private final Ebank ebank;

    public EbankController(final Ebank ebankService) {
        this.ebank = ebankService;
    }

    public void selectLanguage(final Language language) {
        if (language != null) {
            ebank.setLocate(language.getLocale());
        }
    }

    public String getMessage(final String key) {
        return ebank.getMessage(key);
    }

    public String checkAccountNumber(final String accountNumber) {
        return ebank.checkAccountNumber(accountNumber);
    }

    public String checkPassword(final String password) {
        return ebank.checkPassword(password);
    }

    public String generateCaptcha() {
        return ebank.generateCaptcha();
    }

    public String checkCaptcha(final String captchaInput,
            final String captchaGenerate) {
        return ebank.checkCaptcha(captchaInput, captchaGenerate);
    }

    public Account createAccount(final String accountNumber,
            final String password) {
        return new Account(accountNumber, password);
    }
}
