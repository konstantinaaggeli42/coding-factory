package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Υπολογίζει τη δύναμη του base^power με μέθοδο.
 */

public class PowerApp {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 0;

        //Data Input
        System.out.println("Input the base and the power: ");
        base = in.nextInt();
        power = in.nextInt();

        //Delegation
        result = pow(base,power);

        //Print Result
        System.out.printf("%d ^ %d = %d\n", base, power, result);

    }

    /**
     * Calculates the base^power
     *
     * @param base      the base.
     * @param power     the exponent.
     * @return          the result of a^b.
     */

    public static int pow(int base, int power) {

        int result = 1;

        for (int i = 1; i <= power; i++) {
            result *= base;
        }

        return result;

    }


}
