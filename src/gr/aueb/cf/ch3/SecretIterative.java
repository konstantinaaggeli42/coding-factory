package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Επαναληπτικά ο χρήστηε πορσπαθεί να μαντέψει
 * τον μυστικό ακέραιο
 */
public class SecretIterative {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        final int SECRET = 12;
        int guess = 0;

        while (true) {
            System.out.println("Guess a number (int): ");
            guess = in.nextInt();

            if (guess != SECRET) {
                System.out.println("Wrong guess, try again!");
                continue;
            }

            System.out.println("Congratulations, you guessed correctly!");
            break;
        }
    }
}
