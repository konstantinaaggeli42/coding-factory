package gr.aueb.cf.ch2;

import java.util.Scanner;

public class YearsToDays {

    public static void main(String[] args) {

        //Δηλωση και αρχικοποιηση
        Scanner in = new Scanner(System.in);
        int inputAgeInYears = 0;
        int ageInDays = 0;
        final int DAYS_IN_YEAR = 365;

        //Data Input
        System.out.println("Input your age in years: ");

        inputAgeInYears = in.nextInt();

        //Process
        ageInDays = inputAgeInYears * DAYS_IN_YEAR;

        //Print results
        System.out.printf("Age in years: %d , Age in days: %d\n", inputAgeInYears, ageInDays);

    }
}
