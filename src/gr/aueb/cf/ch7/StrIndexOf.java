package gr.aueb.cf.ch7;

/**
 * Επιστρέφει την πρώτη θέση εμφάνισης ενός χαρακτήρα
 * ή ενός substring μέσα σε ένα άλλο String.
 */

public class StrIndexOf {

    public static void main(String[] args) {

        String s = "Coding Factory";

        int positionOding = s.indexOf("oding");
        System.out.println("The index of 'oding' is: " + positionOding);

        int positionofLasto = s.lastIndexOf("o");
        System.out.println("The index of 'o' is: " + positionofLasto);

        String filename = "hello.txt";
        String extension = filename.substring(filename.lastIndexOf(".") + 1);
        System.out.println("The extension is: " + extension);

        String filenamewithoutExtension = filename.substring(0, filename.lastIndexOf("."));
        System.out.println("The filename without extension is: " + filenamewithoutExtension);

        // charAt
        char ch = s.charAt(0);
        System.out.println("The first character is: " + ch);

    }
}
