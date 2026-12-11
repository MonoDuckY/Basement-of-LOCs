package controller;

import bo.Ebank;
import bo.EbankInputer;
import entity.Account;
import entity.Language;
import utils.ValidatedInput;

public final class EbankController {

    private final Ebank ebank;
    private final EbankInputer ebankInputer;

    public EbankController(final ValidatedInput validatedInput) {
        this.ebank = new Ebank();
        this.ebankInputer = new EbankInputer(validatedInput, this.ebank);
    }

    public String login(final Language language) {
        if (language != null) {
            ebank.setLocate(language.getLocale());
        }
        Account account = ebankInputer.inputAccount();
        String captcha = ebank.generateCaptcha();
        ebankInputer.inputAndVerifyCaptcha(captcha);
        return ebank.getMessage("login.success")
                + " (" + account.getAccountNumber() + ")";
    }
}
