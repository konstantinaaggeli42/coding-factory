package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο που συμβολίζει θερμοκρασία
 * και το πρόγραμμα αποφασίζει αν η θερμοκρασία είναι μικρότερη
 * από 0 ή όχι και αποθηκεύει το ααποτέλεσμα σε μια μεταβλητή boolean
 * έστω isTempBelowZero.
 */
public class TemperatureApp {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int temperature = 0;
        boolean isTempBelowZero = false;

        System.out.println("Εισάγετε την θερμοκρασία (ακέραια τιμή): ");
        temperature = in.nextInt();

        isTempBelowZero = temperature < 0;

        System.out.println("Η θερμοκρασία είναι κάτω απο το μηδέν¨" + isTempBelowZero);

    }
}
