package gr.aueb.cf.ch2;

/**
 * Typecast Demo
 */
public class TypecastApp {

    public static void main(String[] args) {
        int myInt = 10;  // int 32-bit
        long myLong = 20L;  // type suffix (because 20 is considered int, we could do it long ourselves using L, even though java does it automatically)

        myInt = (int)myLong;    // Error-prone
        myLong = myInt;     // Αυτόματα typecast


    }
}
