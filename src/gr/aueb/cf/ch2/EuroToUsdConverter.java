package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * The user inputs an integer cost in euros
 * and the app converts it to usd με βαση μια ισοτιμια
 * let's say that 1 euro = 99 US cents
 */
public class EuroToUsdConverter {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Input
        final int PARITY = 99;
        final int CENTS_PER_DOLLAR = 100;

        int inputEuros = 0;
        int totalUsaCents = 0;
        int usaCents = 0;
        int usaDollars = 0;

        // Data input
        System.out.println("Input Euros: ");
        inputEuros = in.nextInt();

        // Process
        totalUsaCents = inputEuros * PARITY;
        usaDollars = totalUsaCents / CENTS_PER_DOLLAR;
        usaCents = totalUsaCents % CENTS_PER_DOLLAR;

        //Print
        System.out.printf("%d euros = %d US Dollars and %d US Cents", inputEuros,  usaDollars, usaCents);

    }
}
