package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει αριθμητή και παρανομαστή
 * για να εκτελέσει μια διαίρεση.
 * Αν ο παρανομαστής είναι 0 δεν μπορεί να εκτελεστεί η διαίρεση,
 * άρα εμφάνισε κατάλληλο μηνυμα.
 *
 * Αν ο αριθμητής είναι 0, τότε αυτό σημαίνει έξοδος απ΄το πρόγραμμα
 */
public class DivisionApp {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int numerator = 0;
        int denominator = 0;
        int result = 0;

        while (true) {

            // Data Input & Validation
            System.out.println("Input numerator");
            numerator = in.nextInt();

            if (numerator == 0) {
                System.out.println("Exit the App");
                break;
            }

            System.out.println("Input denominator");
            denominator = in.nextInt();

            if (denominator == 0) {
                System.out.println("Denominator can't be 0, try again");
                continue;
            }

            // Process
            result = numerator / denominator;

            // Print
            System.out.printf("The result is: %,d\n", result);
        }


    }

}
