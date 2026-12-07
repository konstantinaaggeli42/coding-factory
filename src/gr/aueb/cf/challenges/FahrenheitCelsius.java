package gr.aueb.cf.challenges;

import java.util.Scanner;

/**
 * Το πρόγραμμα μετατρέπει ακέραιες θερμοκρασίες
 * Fahrenheit to Celsius
 */
public class FahrenheitCelsius {

    public static void main(String[] args) {

        //Δήλωση και αρχικοποίηση των μεταβλητών
        Scanner scanner = new Scanner(System.in);

        int numF = 0;
        int result = 0;

        //Input (εισσαγωγή απο keyboard)
        System.out.println("Εισάγετε ακέραια θερμοκρασία Fahrenheit: ");

        numF = scanner.nextInt();

        //Process

        result =  5 * (numF - 32) / 9;

        //Print results

        System.out.printf("Η ακέραια τιμή Fahrenheit: %d ισούται με την ακέραια τιμή Κελσίου: %d\n", numF, result);

    }
}
