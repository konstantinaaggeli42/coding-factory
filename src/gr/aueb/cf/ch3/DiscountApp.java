package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * User inputs the price of a product and the discount percentage
 * Then the app calculates the final price
 *
 * Rules:
 *  price == 0 -> Εξοδος
 *  price > 0
 *  discount > 0 && discount <= 100
 */
public class DiscountApp {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int price = 0;
        int discount = 0;
        int finalPrice = 0;


        while (true) {

            System.out.println("Input the price of the product (Exit with 0): ");
            price = in.nextInt();

            if (price == 0) {
                System.out.println("Exit the app. ");
                break;
            }

            if (price < 0) {
                System.out.println("Price can't be lower than 0, try again.");
                continue;
            }


            System.out.println("Input the discount (0-100): ");
            discount = in.nextInt();

            if (discount < 0 || discount > 100) {
                System.out.println("Discount must be between 0-100, try again.");
                continue;
            }

            finalPrice = price * (100 - discount) / 100;

            System.out.println("The final price after the discount is: " + finalPrice);

        }

        System.out.println("Thank you for using the app!");

    }
}
