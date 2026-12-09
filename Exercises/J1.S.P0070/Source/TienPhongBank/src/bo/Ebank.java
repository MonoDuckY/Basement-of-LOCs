package bo;

import java.util.Locale;
import java.util.Random;
import java.util.ResourceBundle;

public final class Ebank {

    private static final String ACCOUNT_PATTERN = "^\\d{10}$";
    private static final String PASSWORD_PATTERN =
            "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,31}$";
    private static final String CAPTCHA_CHARS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int CAPTCHA_LENGTH = 5;
    private static final String VI_LANGUAGE = "vi";
    private static final String VI_BUNDLE = "Vi";
    private static final String EN_BUNDLE = "En";

    private final Random random;
    private ResourceBundle bundle;

    public Ebank() {
        this.random = new Random();
        setLocate(Locale.ENGLISH);
    }

    public void setLocate(final Locale locate) {
        String bundleName = EN_BUNDLE;
        if (locate != null && VI_LANGUAGE.equalsIgnoreCase(
                locate.getLanguage())) {
            bundleName = VI_BUNDLE;
        }
        this.bundle = ResourceBundle.getBundle(bundleName, Locale.ROOT);
    }

    public String getMessage(final String key) {
        return bundle.getString(key);
    }

    public String checkAccountNumber(final String accountNumber) {
        if (accountNumber != null && accountNumber.matches(ACCOUNT_PATTERN)) {
            return "";
        }
        return getMessage("account.error");
    }

    public String checkPassword(final String password) {
        if (password != null && password.matches(PASSWORD_PATTERN)) {
            return "";
        }
        return getMessage("password.error");
    }

    public String generateCaptcha() {
        StringBuilder captcha = new StringBuilder(CAPTCHA_LENGTH);
        int poolSize = CAPTCHA_CHARS.length();
        for (int i = 0; i < CAPTCHA_LENGTH; i++) {
            char ch = CAPTCHA_CHARS.charAt(random.nextInt(poolSize));
            captcha.append(ch);
        }
        return captcha.toString();
    }

    public String checkCaptcha(final String captchaInput,
            final String captchaGenerate) {
        if (captchaInput != null && !captchaInput.isEmpty()
                && captchaGenerate != null
                && captchaGenerate.contains(captchaInput)) {
            return "";
        }
        return getMessage("captcha.error");
    }
}
