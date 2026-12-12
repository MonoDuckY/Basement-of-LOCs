package bo;

import entity.Account;
import entity.Captcha;
import entity.Locate;
import java.util.ResourceBundle;
import utils.MessageUtils;

public class EBankBO {

    private final AccountBO accountBO;
    private final CaptchaBO captchaBO;

    private ResourceBundle bundle;

    public EBankBO() {

        accountBO = new AccountBO();

        captchaBO = new CaptchaBO();

        setLocate(Locate.ENGLISH);
    }

    // Change language
    public void setLocate(Locate locate) {

        bundle = MessageUtils.loadBundle(locate);
    }

    // Get message from properties file
    public String getMessage(String key) {

        return bundle.getString(key);
    }

    // Check account number
    public String checkAccountNumber(String accountNumber) {

        Account account = new Account(accountNumber, null);

        String messageKey = accountBO.checkAccountNumber(account);

        return getMessage(messageKey);
    }

    // Check password
    public String checkPassword(String password) {

        Account account = new Account(null, password);

        String messageKey = accountBO.checkPassword(account);

        return getMessage(messageKey);
    }

    // Generate captcha
    public String generateCaptcha() {

        Captcha captcha = captchaBO.generateCaptcha();

        return captcha.getCode();
    }

    // Check captcha
    public String checkCaptcha(String captchaInput, String captchaGenerate) {

        Captcha captcha = new Captcha(captchaGenerate);

        String messageKey = captchaBO.checkCaptcha(
                captchaInput,
                captcha
        );

        return getMessage(messageKey);
    }
}