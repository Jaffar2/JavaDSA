package javaDSA;

import java.util.Scanner;

public class DaySwitchCase {
    public static void main(String[] args) {

        // write a program to print the day based on the day number 1 to 7 (Mon to sunday)
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the day number: ");
        int day = sc.nextInt();
        sc.close();

        switch(day) {
            case 1 -> System.out.println("MONDAY");
            case 2 -> System.out.println("TUESDAY");
            case 3 -> System.out.println("WEDNESDAY");
            case 4 -> System.out.println("THURSDAY");
            case 5 -> System.out.println("FRIDAY");
            case 6 -> System.out.println("SATURDAY");
            case 7 -> System.out.println("SUNDAY");
            default -> System.out.println("HOLIDAY OR INVALID DAY");


        }
    }
}
