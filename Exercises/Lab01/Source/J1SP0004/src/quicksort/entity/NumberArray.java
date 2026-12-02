package quicksort.entity;

/**
 * Entity that holds the integer array used by the program.
 */
public final class NumberArray {

    /** Raw element storage. */
    private final int[] elements;

    /**
     * Creates an array holder of the given size.
     *
     * @param size number of elements
     */
    public NumberArray(final int size) {
        this.elements = new int[size];
    }

    /**
     * Returns the raw element storage.
     *
     * @return the underlying int array
     */
    public int[] getElements() {
        return elements;
    }

    /**
     * Sets the element at the given index.
     *
     * @param index position to write
     * @param value value to store
     */
    public void setElement(final int index, final int value) {
        elements[index] = value;
    }

    /**
     * Formats the array as [1, 2, 3].
     *
     * @return textual representation of the array
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < elements.length; i++) {
            sb.append(elements[i]);
            if (i < elements.length - 1) {
                sb.append(", ");
            }
        }
        return sb.append("]").toString();
    }
}
