package javaDSA;

/**
 * Prints the multiplication table (1 to 10) for a given integer
 * formatted as "num x i = result" using a basic for-loop.
 */
public class MultiplicationTable {

    public static void main(String[] args) {

        int num = 5;

        // Loop from 1 to 10 to generate and display each multiple of num
        for (int i = 1; i <= 10; i++) {
            int ans = num * i;
            System.out.println(num + " x " + i + " = " + ans);
        }
    }
}