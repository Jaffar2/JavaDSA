package javaDSA;

import java.util.Scanner;

public class DivisibleByThreeOrFive {
    public static void main(String[] args) {

        // write a program to print the value if it is divisible by 3 or 5.
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value: ");
        int value = sc.nextInt();
        sc.close();

        if(value % 3 == 0 || value % 5 == 0){
            System.out.println("found value: " + value);
        }

    }
}
