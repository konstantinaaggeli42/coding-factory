package gr.aueb.cf.ch5;

/**
 *  Ορίζει μια μέθοδο void swap(int a, int b)
 *  η οποία έχει στόχο να ανταλλάξει αμοιβαία (mutually exchange)
 *  τις τιμές των α, β.
 *  Δηλαδή a ->  & b -> a
 */

public class SwapApp {

    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.printf("Before swap: a = %d, b = %d\n", a, b);

        swap(a,b);

        System.out.printf("After swap: a = %d, b = %d\n", a, b);

    }

    /**
     * Swaps the values of a & b
     *
     * @param a     the first int to swap
     * @param b     the second int to swap.
     */
    public static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;

    }

    // It doesn't swap -> because a and b work by value, copies are created in 'swap'


}
