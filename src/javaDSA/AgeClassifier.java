package javaDSA;
import java.util.Scanner;
public class AgeClassifier {

    public static void main(String[] args) {
        // write a program to divide people in 3 age groups
        // depending up on their age : Below 12 = child , 12 to 18 teenager & above 18 = adult

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the age : ");
        int age = sc.nextInt();
        sc.close();

        if (age < 0){
            System.out.println("invalid age or baby");
        }
        else if(age <12){
            System.out.println("child");
        }else if((age >=12) && (age<=18)){
            System.out.println("teenager");
        }else{
            System.out.println("adult");
        }


    }
}
