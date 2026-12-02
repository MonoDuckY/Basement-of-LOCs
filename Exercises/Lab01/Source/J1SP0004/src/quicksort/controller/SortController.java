package quicksort.controller;

import quicksort.bo.QuickSortBO;
import quicksort.entity.NumberArray;
import quicksort.utils.RandomGenerator;

/**
 * Controller: coordinates the data flow between the user
 * interface, the random generator and the sorting logic.
 */
public final class SortController {

    /** Produces random arrays on demand. */
    private final RandomGenerator generator = new RandomGenerator();

    /** Applies the quick sort business logic. */
    private final QuickSortBO sorter = new QuickSortBO();

    /**
     * Creates a random array of the given size.
     *
     * @param size number of elements, also the value bound
     * @return a NumberArray filled with random values
     */
    public NumberArray createRandomArray(final int size) {
        return generator.generate(size, size);
    }

    /**
     * Sorts the given array in place.
     *
     * @param array array to sort
     */
    public void sort(final NumberArray array) {
        sorter.sort(array.getElements());
    }
}
