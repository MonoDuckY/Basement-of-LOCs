package controller;

import bo.EBankBO;
import entity.Locate;

public class EbankController {

    private final EBankBO ebankBO;

    public EbankController(EBankBO ebankBO) {

        this.ebankBO = ebankBO;
    }

    // Change language
    public void setLocate(Locate locate) {

        ebankBO.setLocate(locate);
    }

    // Check account number
    public String checkAccountNumber(String accountNumber) {

        return ebankBO.checkAccountNumber(accountNumber);
    }

    // Check password
    public String checkPassword(String password) {

        return ebankBO.checkPassword(password);
    }

    // Generate captcha
    public String generateCaptcha() {

        return ebankBO.generateCaptcha();
    }

    // Check captcha
    public String checkCaptcha(String captchaInput, String captchaGenerate) {

        return ebankBO.checkCaptcha(captchaInput, captchaGenerate);
    }

    // Get message
    public String getMessage(String key) {

        return ebankBO.getMessage(key);
    }
}