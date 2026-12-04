package javaDSA;
import java.util.Scanner;
public class EvenAndDivisibleByThree {
    public static void main(String[] args) {

        //write a program to print the value if it is even and divisible by 3
         Scanner sc = new Scanner(System.in);
         System.out.println("enter the value: ");
         int value = sc.nextInt();
         sc.close();

        if (value % 2 ==0 && value % 3==0) {
            System.out.println("found value: " + value);
        }

    }
}
