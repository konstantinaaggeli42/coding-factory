package gr.aueb.cf.ch7;

/**
 * Δοθέντος ενός String, μετατρέπει σε κεφαλαία-πεζά εναλλάξ.
 * Πχ. "Coding Factory" -> "CoDiNg FaCtOrY"
 *
 * Character wrapper class ->
 * Character.isLetter()
 * Character.toUpperCase()
 * Character.toLowerCase()
 */

public class UpperAndLowerCase {

    public static void main(String[] args) {

        String s = "Coding Factory";
        String result = getUpperAndLowerCase(s);
        System.out.println(result);

    }

    public static String getUpperAndLowerCase(String s) {
        char ch;
        int letterIndex = 0;

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            ch = s.charAt(i);
            if (Character.isLetter(ch)){
                ch = letterIndex % 2 == 0
                        ? Character.toUpperCase(ch)
                        : Character.toLowerCase(ch);
                letterIndex ++;
            }
            sb.append(ch);
        }

        return sb.toString();
    }

}
