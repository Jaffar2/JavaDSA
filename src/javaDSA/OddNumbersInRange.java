package javaDSA;

public class OddNumbersInRange {
    // Prints all odd numbers strictly greater than 50 up to 'num' (inclusive)
    static void printOddNumbersInRange(int num){
        // Start at 50 to skip smaller numbers that cannot satisfy (i > 50)
        for(int i = 50; i <=num; i++){
            // Keep only numbers that are odd (remainder != 0) AND greater than 50
            if(i % 2 != 0 && i > 50){
                System.out.println(i + " ");
            }
        }

    }

    public static void main(String[] args) {
        // Test with upper bound 100 -> prints 51, 53, 55, ..., 99
        OddNumbersInRange.printOddNumbersInRange(100);

    }
}
