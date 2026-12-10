package javaDSA;

public class PrintDigitsOfNum {
    // Prints each digit of num on a single line in reverse order (right to left)
    static void printDigitNumbers(int num){

        while(num !=0){
            int digit = num % 10; // Extract the last digit
            System.out.print(digit + " ");
            num = num/10;  // Remove the last digit
        }

    }

    public static void main(String[] args) {
        // Expected output: 5 3 2 4
        PrintDigitsOfNum.printDigitNumbers(4235);

    }
}
