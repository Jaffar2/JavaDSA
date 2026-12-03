package javaDSA;

import java.util.Scanner;
public class EvenOdd {
    public static void main(String[] args) {
        // check the number even OR Odd
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number: ");
        int number = sc.nextInt();
        sc.close();

    //    if(number % 2 == 0){
    //        System.out.println("even");
    //    }else{
     //       System.out.println("odd");
    //    }

        String result = (number % 2 == 0) ? "even" : "odd";
        System.out.println("answer is :: " + result);
    }
}
