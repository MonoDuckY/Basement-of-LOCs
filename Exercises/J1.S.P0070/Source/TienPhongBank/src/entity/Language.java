package entity;

import java.util.Locale;

public enum Language {

    VIETNAMESE(new Locale("vi")),
    ENGLISH(Locale.ENGLISH);

    private final Locale locale;

    Language(final Locale langLocale) {
        this.locale = langLocale;
    }

    public Locale getLocale() {
        return locale;
    }
}
