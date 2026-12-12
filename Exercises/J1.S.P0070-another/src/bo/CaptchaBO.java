package bo;

import entity.Captcha;
import java.util.Random;

public class CaptchaBO {

    private static final String CHARACTERS =
            "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";

    private static final int CAPTCHA_LENGTH = 5;

    private final Random random = new Random();

    // Generate random captcha
    public Captcha generateCaptcha() {

        StringBuilder captchaCode = new StringBuilder();

        for (int i = 0; i < CAPTCHA_LENGTH; i++) {

            int index = random.nextInt(CHARACTERS.length());

            captchaCode.append(CHARACTERS.charAt(index));
        }

        return new Captcha(captchaCode.toString());
    }

    // Check captcha
    public String checkCaptcha(String captchaInput, Captcha captcha) {

        if (captcha == null || captcha.getCode() == null
                || captchaInput == null || captchaInput.trim().isEmpty()) {

            return "captcha.invalid";
        }

        String input = captchaInput.trim();

        if (captcha.getCode().contains(input)) {

            return "captcha.valid";
        }

        return "captcha.invalid";
    }
}