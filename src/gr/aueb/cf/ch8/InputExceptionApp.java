package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Το {@Link InputMismatchException} δημμιουργείται
 * όταν η είσοδος δεν ταιριάζει με τον αναμενώμενο τύπο.
 *
 * Πχ. Αν ζητήσουμε απ' τον χρήστη να εισάγει έναν ακέραιο και
 * ο χρήστης εισάγει ένα String που δεν είναι ακέραιος.
 */

public class InputExceptionApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = 0;

        System.out.println("Εισάγετε έναν ακέραιο: ");

        if(!sc.hasNextInt()) {
            System.out.println("Σφάλμα: Η είοδος δεν είναι έγκυρος ακέραιος αριθμός.");
            return;     //Τερματίζουμε το πρόγραμμα αν η είσοδος δεν είναι έγκυρη
        }

        num = sc.nextInt();

        System.out.println("Ο αριθμός που εισάγατε είναι: " + num);

    }
}
