package gr.aueb.cf.ch5;

/**
 * Ορίζει τις μεθόδους isEven & isOdd
 * για τον έλεγχο ενός ακεραίου, αν είναι άρτιος ή περιττός.
 */
public class EvenOrOddApp {

    public static void main(String[] args) {
        int num = 10;
        boolean isEven = false;

        isEven = isEven(num);

        System.out.println(isEven);

    }

    /**
     * Evaluates if an int is even or not.
     *
     * @param a     the int to evaluate.
     * @return      true if a is even, false otherwise.
     */
    public static boolean isEven(int a) {
         return a % 2 == 0;

    }

    /**
     * Evaluates if an int is odd or not.
     *
     * @param a     the int to ecaluate.
     * @return      true if a is odd, false otherwise
     */
    public static boolean isOdd(int a){
        return !isEven(a);

    }
}
