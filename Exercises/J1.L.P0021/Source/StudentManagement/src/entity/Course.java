package entity;

public enum Course {
    JAVA("Java"),
    DOT_NET(".Net"),
    CPP("C/C++");

    private final String displayName;

    Course(final String courseDisplayName) {
        this.displayName = courseDisplayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Course fromInput(final String rawInput) {
        if (rawInput == null) {
            return null;
        }
        String normalized = rawInput.trim();
        if ("1".equals(normalized) || "java".equalsIgnoreCase(normalized)) {
            return JAVA;
        }
        if ("2".equals(normalized) || ".net".equalsIgnoreCase(normalized)
                || "net".equalsIgnoreCase(normalized)) {
            return DOT_NET;
        }
        if ("3".equals(normalized) || "c/c++".equalsIgnoreCase(normalized)) {
            return CPP;
        }
        return null;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
