package javaDSA;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility drill demonstrating generic list traversal with null safety.
 * Uses a single reusable method to print lists of any reference type.
 */
public class ArrayListPrint {

    /**
     * Prints each element of the given list on its own line.
     * <T> is a generic type parameter, allowing this method to accept
     * List<Integer>, List<String>, or any other object-based List.
     */
    public static <T> void printAlist(List<T> list) {
        // Guard clause prevents NullPointerException if a caller passes null.
        if (list == null) {
            return;
        }
        // Index-based loop; safely does nothing if the list is empty (size == 0).
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }

    public static void main(String[] args) {
        // Wrap List.of(...) in ArrayList so the list remains mutable if needed later.
        List<Integer> nums = new ArrayList<>(List.of(4, 5, 6, 7, 8));
        printAlist(nums);

        // Reuse the same generic helper with a different element type (String).
        List<String> names = new ArrayList<>(List.of("Jaf", "Automation"));
        printAlist(names);
    }
}
