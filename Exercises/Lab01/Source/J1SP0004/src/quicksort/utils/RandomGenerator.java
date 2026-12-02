package quicksort.utils;

import quicksort.entity.NumberArray;
import java.util.Random;

/**
 * Utility that fills a NumberArray with random integers
 * in the range [0, bound].
 */
public final class RandomGenerator {

    /** Source of pseudo-random values. */
    private final Random random = new Random();

    /**
     * Generates an array filled with random values.
     *
     * @param size  number of elements to generate
     * @param bound inclusive upper bound of each value
     * @return a NumberArray holding the random values
     */
    public NumberArray generate(final int size, final int bound) {
        NumberArray array = new NumberArray(size);
        for (int i = 0; i < size; i++) {
            array.setElement(i, random.nextInt(bound + 1));
        }
        return array;
    }
}
