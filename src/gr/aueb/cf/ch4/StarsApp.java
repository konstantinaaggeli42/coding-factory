package gr.aueb.cf.ch4;

/**
 * Εκτυπώνει οριζόντια, κάθετα,
 * από 1...10, απο 10...1, 10χ10
 * αστεράκια.
 */
public class StarsApp {
    public static void main(String[] args) {

        // Δέκα οριζόντια αστεράκια.
         for (int i = 1; i <= 10; i++) {
             System.out.print("*");
         }

        // Δέκα κάθετα αστεράκια.
        for (int i = 1; i <= 10; i++) {
            System.out.println("*");
        }

        // 10x10 αστεράκια
        for (int  i = 1; i <= 10; i++) {

            for (int j = 1; j <= 10; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // 1η γραμμή 1 αστεράκι, 2η γραμμή 2 αστεράκια ... 10η γραμμή 10 αστεράκια
        for (int  i = 1; i <= 10; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // 1η γραμμή 10 αστεράκια, 2η γραμμή 9 αστεράκια ... 10η γραμμή 1 αστεράκι
        for (int  i = 1; i <= 10; i++) {

            for (int j = 10; j >= i; j--) {
                System.out.print("*");
            }

            System.out.println();
        }


    }
}
