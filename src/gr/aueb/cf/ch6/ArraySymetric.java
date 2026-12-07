package gr.aueb.cf.ch6;

/**
 * Συμετρικός πινακας: ένας πίνακας που διαβάζεται το ίδιο από τα δεξιά προς τα αριστερά
 * και απο τα δεξιά προς τα αριστερά
 *
 * Πχ. ο πίνακας {1, 2, 3, 2, 1}
 */

public class ArraySymetric {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 1};
        int[] arr2 = {1, 2, 3, 3, 2, 1};
        int[] arr3 = {1, 2, 3, 4, 5};

        System.out.println(isArraysSymmetric(arr));
        System.out.println(isArraysSymmetric(arr2));
        System.out.println(isArraysSymmetric(arr3));

        System.out.println(isArraysSymmetricV2(arr));
        System.out.println(isArraysSymmetricV2(arr2));
        System.out.println(isArraysSymmetricV2(arr3));

    }

    //Μέθοδος που ελέγχει αν ένας πίνακας είναι συμμετρικός

    public static boolean isArraysSymmetric(int[] arr){
        if (arr == null) return false;

        for (int i = 0; i < arr.length / 2; i++) {
            if (arr[i] != arr[arr.length - 1 - i]) {
                return false;

            }
        }
        return true;

    }

    // Preferred Version
    /**
     * Ελέγχει αν ένας πίνακας είναι συμμετρικός.
     *
     * @param arr Ο πίνακας ακεραίων.
     * @return true αν ο πίνακας είναι συμμετρικός, αλλιώς false.
     */

    public static boolean isArraysSymmetricV2(int[] arr){
        if (arr == null) return false;

        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            if (arr[i] != arr[j]) {
                return false;
            }
        }
        return true;

    }

}
