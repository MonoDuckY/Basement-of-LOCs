package quicksort.ui;

import quicksort.controller.SortController;
import quicksort.entity.NumberArray;
import quicksort.utils.InputValidator;

/**
 * Console user interface of the Quick Sort program (J1.S.P0004).
 */
public final class SortUI {

    /** Validates the size entered by the user. */
    private final InputValidator input = new InputValidator();

    /** Drives the program data flow. */
    private final SortController controller = new SortController();

    /**
     * Runs the flow: read size, show unsorted then sorted array.
     */
    public void run() {
        int size = input.readPositiveInt("Enter Number of array: ");
        NumberArray array = controller.createRandomArray(size);
        System.out.println("Unsorted: " + array);
        controller.sort(array);
        System.out.println("Sorted: " + array);
    }
}
