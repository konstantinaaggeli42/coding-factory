package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Δημιουργείται ένα {@Link ArithmeticException}
 * Χωρίς να το χειριστούμε
 *
 * Το πρόγραμμα ζητάει απο τον χρήστη δύο ακεραίους και στη συνέχεια
 * εκτελεί τη διαίρεση του πρώτου με τον δεύτερο.
 * Αν αν ο δεύτερος ακέραιος είναι 0, τότε αποτυγχάνει η διαίρεση
 * και δημιουργείται Arithmetic Exception
 */
public class Arithmetic1App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num1 = 0;
        int num2 = 0;
        int result = 0;

        System.out.println("Εισάγετε δύο ακεραίους: ");
        num1 = sc.nextInt();
        num2 = sc.nextInt();

        result = num1 / num2;   //αν ο num2 είναι 0, τότε δημιουργείται Arithmetic Exception

        System.out.println("ΤΟ αποτέλεσμα είναι: " + result);

    }
}
