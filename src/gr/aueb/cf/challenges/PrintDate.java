package gr.aueb.cf.challenges;

import java.util.Scanner;

/**
 * This will be printing the numbers a user inputs in date-form
 */
public class PrintDate {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Δηλωση και αρχικοποιηση
        int day = 0;
        int month = 0;
        int year = 0;

        //Input from keyboard
        System.out.println("Add a day: ");
        day = scanner.nextInt();

        if (day <= 31) {
            System.out.println("Add a month: ");
            month = scanner.nextInt();

            if (month <= 12) {
                System.out.println("Add a year: ");
                year = scanner.nextInt();

                if (year <= 9999) {
                    System.out.printf("The date is : %02d/%02d/%02d\n", day, month, year %100);
                }

            }

        }

    }

}
