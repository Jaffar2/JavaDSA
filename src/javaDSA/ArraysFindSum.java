package javaDSA;


public class ArraysFindSum {
    // Calculates and returns the total of all numbers in the array
    public static int sumOfElements(int[] arr) {
        // Start running total at zero
        int sum = 0;
        // Loop through each element in the array and add it to sum
        for (int i = 0; i < arr.length; i++) {
              sum = sum+ arr[i];
        }
         return sum;
    }

    public static void main(String[] args) {
        int arr [] = {3, 4, 7 , 6};
        // Call method and print the result
       int total = sumOfElements(arr);
        System.out.println("sum of array elements: " + total);
    }

}
