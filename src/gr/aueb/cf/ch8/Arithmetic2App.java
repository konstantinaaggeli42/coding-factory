package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Χειρίζεται το Arithmetic Exception με try-catch
 */

public class Arithmetic2App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        try {
            System.out.println("Εισάγετε δύο ακεραίους: ");
            num1 = sc.nextInt();
            num2 = sc.nextInt();

            result = num1 / num2;   //αν ο num2 είναι 0, τότε δημιουργείται Arithmetic Exception

            System.out.println("Τo αποτέλεσμα είναι: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Σφάλμα: δεν μπορεί να γίνει διαίρεση με το μηδέν.");
        }

    }
}
