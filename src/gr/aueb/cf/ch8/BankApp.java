package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Η {@Link BankApp} παρέχει ία μόνο υπηρεσία,
 * την υπηρεσία κατάθεσης.
 */
public class BankApp {

    static double balance = 0.0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = 0.0;

        try {
            System.out.println("Εισάγετε το ποσό κατάθεσης: ");
            amount = sc.nextDouble();

            deposit(amount);

            System.out.println("Η κατάθεση ολοκληρώθηκε. Το νέο υπόλοιπο είναι: " + balance);
        } catch (Exception e) {
            System.out.println("Η κατάθεση απέτυχε.");
        }

    }


    /**
     * Καταθέτει ένα ποσό στο υπόλοιπο του λογαριασμού.
     *
     * @param amount        Το ποσό που καταθέτει. Πρέπει να είναι θετικός.
     * @throws Exception    Αν το ποσό είναι αρνητικό. Δημιουργεί εξαίρεση.
     */
    public static void deposit(double amount) throws Exception {    // checked exceptions
        try {
            if(amount < 0) throw new Exception("Το ποσό κατάθεσης δεν μπορεί να έιναι αρνητικό");   // custom exception
            balance += amount;
        } catch (Exception e) {
            // serr + tab (κονσόλα με red)
            System.err.println("Σφάλμα: " + e.getMessage());    // logging
            throw e;                                            // rethrow
        }
    }
}
