package javaDSA;

public class ArraysSearchElement {
    // Searches for key in the array and returns its index, or -1 if not found
    public static int searchElement(int [] arr, int key){
        // Start at 0 so the first element is included in the search
        for(int i = 0; i < arr.length; i++){
            // Return immediately on the first match
            if(arr[i] == key){
                return i;

            }
        }
        // -1 signals that key was not present in the array
        return -1;
    }

    public static void main(String[] args) {
        // Target value to search for and sample input array
        int key = 18;
        int arr [] = {10, 30, 29, 18, 23};
        // Run search and print the resulting index (or -1 if missing)
        int ans = searchElement(arr, key);
        System.out.println("index found : " + ans);
    }
}
