package gr.aueb.cf.ch2;

/**
 * Expression Syntax Demo
 */
public class Expressions2 {

    public static void main(String[] args) {

        //Δηλωση και αρχικοποιηση μεταβλητων
        int num1 = 20;
        int num2 = 60;
        int num3 = 25;
        int result = 0;
        int times = 10;
        int counter = 0;
        int rightDigit = 0;
        int leftDigit = 0;


        //Επεξεργασια με Expressions
        result = (num1 +20) * (num2 - 30);
        counter = times++;  // post-increment,  counter -> 10, times -> 11
                            // or counter = times;  times++;


        counter = ++times;  // pre-increment, counter -> 11, times -> 11
                            // or times++;  counter = times;

        leftDigit = num3 / 10;  // Η διαίρεση ακεραίων δίνει ακέραιο
        rightDigit = num3 % 10;

        //Εκτυπωση αποτελεσματων
        System.out.println("Result: " + result);
        System.out.println("Counter: " + counter);
        System.out.println("Left: " + leftDigit);
        System.out.println("Right: " + rightDigit);


    }
}
