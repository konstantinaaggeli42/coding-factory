package gr.aueb.cf.ch5;

/**
 * Υπολογίζει το άθροισμα δύο ακεραίων
 * με τη χρήση μεθόδου.
 */

public class AddMethodApp {

    public static void main(String[] args) {

        int a = 0;
        int b = 0;
        int sum = 0;

        sum = add(a, b);

        System.out.println("Το άθροισμα είναι: " + sum);

    }

    public static int add(int a, int b) {

        return a + b;

//          ** OR **
//        // Δήλωση και αρχικοποίηση μεταβλητών
//        int sum = 0;
//
//        // Process
//        sum = a + b;
//
//        // Εεπιστροφή του αποτελέσματος
//        return sum;

    }
}
