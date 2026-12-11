package bo;

import entity.Account;
import utils.ValidatedInput;

public final class EbankInputer {

    private final ValidatedInput input;
    private final Ebank ebank;

    public EbankInputer(final ValidatedInput validatedInput,
            final Ebank ebankService) {
        this.input = validatedInput;
        this.ebank = ebankService;
    }

    public Account inputAccount() {
        String accountNumber = input.read(
                ebank.getMessage("account.prompt") + " ",
                ebank::checkAccountNumber);
        String password = input.read(
                ebank.getMessage("password.prompt") + " ",
                ebank::checkPassword);
        return new Account(accountNumber, password);
    }

    public void inputAndVerifyCaptcha(final String captcha) {
        System.out.println(
                ebank.getMessage("captcha.label") + " " + captcha);
        input.read(
                ebank.getMessage("captcha.prompt") + " ",
                captchaInput -> ebank.checkCaptcha(captchaInput, captcha));
    }
}
