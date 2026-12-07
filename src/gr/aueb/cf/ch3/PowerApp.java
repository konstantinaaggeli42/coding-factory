package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Calculates the base^power. The user inputs the base and the power
 * the App calculates it and prints the result
 */

public class PowerApp {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        //Input
        int base = 0;
        int power = 0;
        int i = 0;
        int result = 1;

        System.out.println("Input base: ");
        base = in.nextInt();

        System.out.println("Input power: ");
        power = in.nextInt();

        while (i <= power) {
            result *= base;
            ++i;

        }

        System.out.printf("The base is %d, the power is %d , and the result is %d\n",base, power, result);


    }
}
