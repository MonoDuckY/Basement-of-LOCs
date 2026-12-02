package checkformat.ui;

/**
 * Program entry point.
 */
public final class Main {

    /** Prevents instantiation of this utility class. */
    private Main() {
    }

    /**
     * Application entry point.
     *
     * @param args command line arguments (unused)
     */
    public static void main(final String[] args) {
        new CheckFormatUI().run();
    }
}
