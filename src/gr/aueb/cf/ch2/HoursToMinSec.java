package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * User inputs an integer for hours. The app turns hours to mins and secs, then prints them all
 */

public class HoursToMinSec {
    public static void main(String[] args) {

        //Input
        Scanner scanner = new Scanner(System.in);
        int inputHours = 0;
        int mins = 0;
        int secs = 0;
        final int MINS_PER_HOUR = 60;
        final int SECS_PER_HOUR = 3600;

        //Input from keyboard
        System.out.println("Input Hours: ");
        inputHours = scanner.nextInt();

        //Process
        mins = inputHours * MINS_PER_HOUR;
        secs = inputHours * SECS_PER_HOUR;

        //Print
        System.out.printf("Hours: %d , Minutes: %d , Seconds: %d\n", inputHours, mins, secs);

    }
}
