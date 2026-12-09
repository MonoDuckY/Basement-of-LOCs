package controller;

import bo.Ebank;
import entity.Account;
import entity.Language;
import ui.EbankUI;

public final class EbankController {

    private final Ebank ebank;
    private final EbankUI ui;

    public EbankController(final Ebank ebankService, final EbankUI ebankView) {
        this.ebank = ebankService;
        this.ui = ebankView;
    }

    public void run() {
        while (true) {
            int choice = ui.showMenuAndGetChoice();
            switch (choice) {
                case EbankUI.OPTION_VIETNAMESE:
                    login(Language.VIETNAMESE);
                    break;
                case EbankUI.OPTION_ENGLISH:
                    login(Language.ENGLISH);
                    break;
                case EbankUI.OPTION_EXIT:
                    return;
                default:
                    break;
            }
        }
    }

    private void login(final Language language) {
        ebank.setLocate(language.getLocale());

        String accountNumber = ui.readValidatedField(
                ebank.getMessage("account.prompt"),
                ebank::checkAccountNumber);
        String password = ui.readValidatedField(
                ebank.getMessage("password.prompt"),
                ebank::checkPassword);

        Account account = new Account(accountNumber, password);

        String captcha = ebank.generateCaptcha();
        ui.showCaptcha(ebank.getMessage("captcha.label"), captcha);
        ui.readValidatedField(
                ebank.getMessage("captcha.prompt"),
                captchaInput -> ebank.checkCaptcha(captchaInput, captcha));

        ui.showMessage(ebank.getMessage("login.success")
                + " (" + account.getAccountNumber() + ")");
    }
}
