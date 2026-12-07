package gr.aueb.cf.ch4;

/**
 * Demo of infinite loop
 * (using for)
 *
 * We also want it to leave a blank line every 10 "Forevers" printed
 */
public class ForeverApp {

    public static void main(String[] args) {

        int count = 0;
        final int MAX_COUNT = 100;


        for(;;) {       // this is an infinite for loop  (like while(true))

            System.out.println("Forever");
            count ++;

            if (count % 10 == 0) System.out.println();

            if (count >= MAX_COUNT) break;
        }

    }
}