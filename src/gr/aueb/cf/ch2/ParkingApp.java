package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Σε έναν χώρο στάθμευσης η 1η ώρα κοστίζει 2 ευρώ (200 λεπτά)
 * και κάθε επιπλέον ώρα κοστίζει 1,5 ευρώ (150 λεπτά)
 *
 * Ο χρήστης εισάγει τον αριθμό των ωρών που στάθμευσε
 * και το πρόγραμμα επιστρέφει το συνολικό κόστος,
 */
public class ParkingApp {

    public static void main(String[] args) {

        // Input
        Scanner in = new Scanner(System.in);

        int inputHours = 0;
        int euros = 0;
        int cents = 0;
        int totalCostInCents = 0;

        final int FIRST_HOUR_PRICE = 200;
        final int EACH_ADDITIONAL_HOUR_COST = 150;
        final int CENTS_PER_EURO = 100;


        // Input data from keyboard
        System.out.println("Input Parking Hours: ");
        inputHours = in.nextInt();

        // Process
        totalCostInCents = FIRST_HOUR_PRICE + (inputHours - 1) * EACH_ADDITIONAL_HOUR_COST;
        euros = totalCostInCents / CENTS_PER_EURO;
        cents = totalCostInCents % CENTS_PER_EURO;

        // Print
        System.out.printf("The total parking cost is: %d euros and %d cents\n", euros, cents);

    }
}
