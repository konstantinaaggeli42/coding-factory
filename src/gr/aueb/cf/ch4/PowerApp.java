package gr.aueb.cf.ch4;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει το base και το power και το πρόγραμμα
 * υπολογίζει και εκτυπώνει το
 * base^power
 *
 * Ex. 2^10 = 1024
 * 2*2*2...
 */

public class PowerApp {

    public static void main(String[] args) {

        //δήλωση και αριχκοποίηση μταβλητών
        Scanner in = new Scanner(System.in);

        int base = 0;
        int power = 0;
        int result = 1;

        //Data input
        System.out.println("Input base and power: ");
        base = in.nextInt();
        power = in.nextInt();

        //Process
        for (int i = 1 ; i <= power ; i++) {
            result *= base;     //result = result * base

        }

        //Εκτύπωση αποτελεσμάτων
        System.out.printf("%d ^ %d = %d\n", base, power, result);


    }
}
