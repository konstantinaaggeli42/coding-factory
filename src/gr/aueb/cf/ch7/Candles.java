package gr.aueb.cf.ch7;

/**
 * Δίνεται ένας πίνακας με τα ύψη κεριών. (πχ [3, 2, 1, 3])
 * Μετρήστε πόσα κεριά έχουν το μέγιστο ύψος.
 *
 * Πχ. είσοδος: [4, 4, 1, 3] τότε η έξοδος: 2
 * (2 κεριά με το μέγιστο ύψος που είναι το 4)
 */
public class Candles {
    public static void main(String[] args) {
        int[] candles = {5, 5, 1, 3, 4, 5, 1, 4};
        System.out.println(candlesCount(candles));

    }

    public static int candlesCount(int[] candles){
        if (candles == null)  return -1;

        int maxHeight = candles[0];
        int count = 0;

        for (int i = 0; i < candles.length; i++) {
            if (candles[i] > maxHeight) {
                maxHeight = candles[i];
            }
        }

        for (int height : candles) {
            if (height == maxHeight) count++;
        }
        return count;

    }

}
