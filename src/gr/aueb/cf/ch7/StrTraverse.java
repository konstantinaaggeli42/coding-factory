package gr.aueb.cf.ch7;

/**
 * Διάσχιση (Traverse) ενός String και reverse
 * με τη χρήση της charAt().
 */

public class StrTraverse {

    public static void main(String[] args) {

        String s = "Coding Factory";

        // String Traverse με την charAt()
        for (int i = 0; i < s.length(); i++){
            System.out.print(s.charAt(i) + " ");
        }
        System.out.println();

        for (int i = s.length() - 1; i >= 0; i--){
            System.out.print(s.charAt(i) + " ");
        }
        System.out.println();

        // String Traverse με την substring()
        for (int i = 0; i < s.length(); i++){
            System.out.print(s.substring(i, i + 1) + " ");
            //In (i, i + 1), it's i+1 because the end index isn't included, so it'd be i+1-1 = i
        }
        System.out.println();

//        for (int i = s.length() - 1; i >= 0; i--){
//            System.out.print(s.substring(i) + " ");
//        }
//        System.out.println();     DOESN'T WORK ***CHECK***

    }
}
