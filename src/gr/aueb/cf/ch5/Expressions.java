package gr.aueb.cf.ch5;

/**
 * Demo for floating point numbers
 */
public class Expressions {

    public static void main(String[] args) {

        final double PI = 3.14;
        int  myInt = 10;
        float myFloat = 10.5f;  // needs typecast (f at the end) since it's a double and doesn't fit in float
        double myDouble = 10.5;
        double result = 0.0;

        result = myInt + myFloat + myDouble;    // auto-widening (they automatically typecast into the largest one)


        System.out.println("result = " + result);
        System.out.printf("formatted result = %.2f\n", result);     //ορίζουμε τα δεκαδικά εδω πχ ειναι 2

        System.out.printf("PI : %.5e", PI);

    }
}
