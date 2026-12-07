package gr.aueb.cf.ch4;

import java.math.BigInteger;
import java.util.Scanner;

/**
 * Υπολογίζει το base ^ power
 * για big integers
 *
 */
public class BigApp {

    public static void main(String[] args) {

        //Δήλωση και αρχικοποίηση
        Scanner in = new Scanner(System.in);

        BigInteger base = BigInteger.ZERO;      // or ... = new BigInteger("0");
        BigInteger power = BigInteger.ZERO;
        BigInteger result = BigInteger.ONE;

        //Input Data
        System.out.println("Input base and power");

        base = in.nextBigInteger();
        power = in.nextBigInteger();

        //Process
        for (int i = 1; i <= power.intValue(); i++) {

            result = result.multiply(base);   // we can't use * (like we use for int), for big int we work with methods

        }

        System.out.printf("%d ^ %d = %,d", base, power, result);


    }
}
