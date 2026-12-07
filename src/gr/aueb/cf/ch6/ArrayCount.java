package gr.aueb.cf.ch6;

/**
 * Μετράει το πλήθος των εμφανίσεων ενός
 * ακεραίου μέσα σε έναν πίνακα.
 */
public class ArrayCount {

    public static void main(String[] args) {

    }

    /**
     * Υπολογίζει το πλήθος των εμφανίσεων ενός στοιχείου
     * σε έναν δοσμένο πίνακα.
     *
     * @param arr   The input array.
     * @param value The value to count.
     * @return The count of occurrences of the value in the array,
     * or -1 if the array is null
     */
    public static int getCount(int[] arr, int value) {
        if (arr == null) return -1;
        int count = 0;

        for (int num : arr) {
            if (num == value) {
                count++;
            }

        }

        return count;
    }

}