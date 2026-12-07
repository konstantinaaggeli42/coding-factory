package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει το άθροισμα των βαθμων σε κάποια μαθήματα,
 * καθώς και το πλήθος των μαθημάτων
 * και το πρόγραμμα υπολογίζει τον μέσο όρο
 * και στη συνέχεια με βάση τον μέσο όρο δίνει στον χρήστη το ακόλουθο feedback:
 *  9-10 Άριστα ,
 *  7-8 Πολύ καλά ,
 *  5-6 Καλά ,
 *  <5 Αποτυχία
 *
 *  Αν το άθροισμα των βαθμων είναι 0, τότε έξοδος
 *
 * Data Rules: το άθροισμα των βαθμών > 0, το πλήθος των μαθημάτων > 0 && != 0
 * Rule (invariant): ο μέσος όρος πρεπει να είναι 0-10
 *
 */
public class GradesApp {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int gradeSum = 0;
        int subjects = 0;
        int gradesAverage = 0;

        while (true) {

            System.out.println("Εισάγετε το άθροισμα των βαθμών σας στα μαθήματα (0 για έξοδο): ");
            gradeSum = in.nextInt();

            if (gradeSum == 0) {
                System.out.println("Έξοδος.");
                break;
            }

             if (gradeSum < 0) {
                 System.out.println("To άθροισμα των βαθμών σας δεν μπορεί να είναι αρνητικό");
                 continue;
            }

            System.out.println("Εισάγετε το πλήθος των μαθημάτων σας: ");
            subjects= in.nextInt();

            if (subjects <= 0) {
                System.out.println("To πλήθος των μαθημάτων σας δεν μπορεί να είναι αρνητικό ή 0");
                continue;
            }

            gradesAverage = gradeSum/subjects;

            if (gradesAverage > 10) {   //implied that: || gradesAverage < 0 (because we used 0 as the exit)
                System.out.println("Error (Ο μέσος όρος πρέπει να είναι 0-10)");
                continue;
            }

            if (gradesAverage >= 9) {
                System.out.println("Άριστα ");
            } else if (gradesAverage >= 7) {    //implied that: && gradesAverage <= 8
                System.out.println("Πολύ καλά ");
            } else if (gradesAverage >= 5) {    //implied that: && gradesAverage <= 6
                System.out.println("Kαλά ");
            } else {
                System.out.println("Αποτυχία ");
            }
        }

    }
}
