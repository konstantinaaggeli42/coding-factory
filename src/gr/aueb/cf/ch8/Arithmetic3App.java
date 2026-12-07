package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Exception handling w/ state checking.
 *
 * Το πρόγραμμα ζητάει απο τον χρήστη δύο ακεραίους και στη συνέχεια
 * εκτελεί τη διαίρεση του πρώτου με τον δεύτερο.
 *
 * Κάνουμε state checking για να αποφύγουμε το Arithmetic Exception
 */

public class Arithmetic3App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        System.out.println("Εισάγετε δύο ακεραίους: ");
        num1 = sc.nextInt();
        num2 = sc.nextInt();


        if (num2 == 0) {
            System.out.println("Σφάλμα: δεν μπορεί να γίνει διαίρεση με το μηδέν.");
        } else {
            result = num1 / num2;   //αν ο num2 είναι 0, τότε δημιουργείται Arithmetic Exception
            System.out.println("Τo αποτέλεσμα είναι: " + result);
        }

    }
}
