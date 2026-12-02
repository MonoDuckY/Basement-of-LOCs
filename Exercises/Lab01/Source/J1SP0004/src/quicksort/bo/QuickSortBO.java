package quicksort.bo;

/**
 * Business logic: sorts an integer array with the quick sort
 * algorithm. Uses divide-and-conquer with the middle element
 * as pivot, as described in the assignment guidelines.
 */
public final class QuickSortBO {

    /**
     * Sorts the given array in ascending order.
     *
     * @param elements array to sort in place
     */
    public void sort(final int[] elements) {
        quickSort(elements, 0, elements.length - 1);
    }

    /**
     * Recursively partitions and sorts the range [left, right].
     *
     * @param a     array being sorted
     * @param left  left bound of the range
     * @param right right bound of the range
     */
    private void quickSort(final int[] a, final int left,
            final int right) {
        if (left >= right) {
            return;
        }
        int pivot = a[left + (right - left) / 2];
        int i = left;
        int j = right;
        while (i <= j) {
            while (a[i] < pivot) {
                i++;
            }
            while (a[j] > pivot) {
                j--;
            }
            if (i <= j) {
                int tmp = a[i];
                a[i] = a[j];
                a[j] = tmp;
                i++;
                j--;
            }
        }
        quickSort(a, left, j);
        quickSort(a, i, right);
    }
}
