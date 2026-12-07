package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Υπολογίζει το παραγοντικό του n! = 1 * 2 * 3 * ... * n
 * όπου το n είναι ακέραιος που τον εισάγει ο χρήστης
 */

public class FactorialApp {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int n = 0;
        int i = 1;
        int result = 1;

        System.out.println("Input n: ");
        n = in.nextInt();

        while (i <= n) {
            result *= i;
            i++;
        }

        System.out.printf("%d! = %d\n " , result);


    }
}
