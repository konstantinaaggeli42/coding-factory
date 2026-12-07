package gr.aueb.cf.ch6;

/**
 * Traverse an Array.
 * επίσκεψη σε κάθε στοιχείο του πίνακα και εκτύπωση.
 */

public class ArrayTraverse {

    public static void main(String[] args) {
        int[] scores = {10, 20,30, 40, 50};

        // Classic for
        for (int i = 0; i < scores.length; i++) {   // if i <= .. then the = would show index out of bounds
            System.out.print(scores[i] + " ");
        }

        // Enhanced for
        for (int element : scores) {            // 'element' is just the name could also be 'num' for ex.
            System.out.print(element + " ");
        }


    }
}
