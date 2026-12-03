package javaDSA;

import java.util.Scanner;

public class userInput {

    public static void main(String[] args) {

        // take user input num1 & num2 and perform addition

        System.out.println(" enter num1 : ");
        Scanner sc = new Scanner(System.in);
        int firstNumber = sc.nextInt();
        System.out.println(" enter num2 : ");
        int secondNumber = sc.nextInt();
        sc.close();

        int sum = firstNumber + secondNumber;
        System.out.println(" user input sum is : " + sum);
    }
}
