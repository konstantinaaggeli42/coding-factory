package gr.aueb.cf.ch3;

import gr.aueb.cf.challenges.PrintDate;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο αριθμό έστω n
 * και το πρόγραμμα υπολογίζει το
 * 1 + 2 + .... + n
 */
public class SumApp2 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int num = 0;
        int sum = 0;
        int i = 1;

        // Data Input
        System.out.println("Εισάγετε έναν ακέραιο για να υπολογίσετε το άθροισμα : ");
        num = in.nextInt();

        // Process
        while (i <= num) {
            sum += i;
            i++;
        }

        // Print
        System.out.println("Το άθροισμα είναι: " + sum);

    }
}
