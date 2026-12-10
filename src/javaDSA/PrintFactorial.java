package javaDSA;

public class PrintFactorial {
    // Calculates and prints the factorial of a positive integer (e.g., 5! = 1 * 2 * 3 * 4 * 5 = 120)
    static void printFactorialOfFive(int num){
        // Start at 1 (not 0) because multiplying by 0 would keep the result at 0
        int factorial = 1;
        // Multiply factorial by every integer from 1 up to num
        for(int i = 1; i<=num; i++){
            factorial = factorial * i;
        }
        // Display the final factorial result
        System.out.println("factorial of " + num + " is : " + factorial);

    }

    public static void main(String[] args) {
        // Call the static method on the class name and pass 5 as the input
        PrintFactorial.printFactorialOfFive(5);
    }
}
