package javaDSA;

import java.util.Scanner;
public class SumOfNNumbers {

    // print the sum of n natural numbers where n is the input
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the n: ");
        int n = sc.nextInt();
        sc.close();

        int sum = 0;
        int num = 1;

        while(num <= n){
           sum = sum + num;
           num++;
        }
        System.out.println(sum);
    }

}
