// [RECURSE] Is an array sorted? Compare arr[i] with arr[i+1] and let recursion check the rest.
public class SortedCheck {

    // [NOTE] Course version: strictly increasing.
    static boolean sorted(int[] arr, int index) {
        // [BASE] base condition: reached the last element, so every pair before it was fine
        if (index >= arr.length - 1) {          // [BASE] '>=' also makes empty and 1-element arrays safe
            return true;
        }
        return arr[index] < arr[index + 1] && sorted(arr, index + 1);   // [RECURSE] calls itself on a smaller problem
    }

    // [NOTE] Non-decreasing (allows duplicates).
    static boolean sortedNonDecreasing(int[] arr, int index) {
        if (index >= arr.length - 1) return true;   // [BASE] base condition: stop recursing here
        return arr[index] <= arr[index + 1] && sortedNonDecreasing(arr, index + 1);   // [RECURSE] calls itself on a smaller problem
    }

    public static void main(String[] args) {
        System.out.println(sorted(new int[]{1, 2, 3, 5, 6, 8}, 0));
        System.out.println(sorted(new int[]{1, 2, 3, 5, 16, 8}, 0));
        System.out.println(sorted(new int[]{1, 2, 2, 3}, 0) + " (duplicates, strict)");
        System.out.println(sortedNonDecreasing(new int[]{1, 2, 2, 3}, 0) + " (duplicates, non-decreasing)");
        System.out.println(sorted(new int[]{}, 0) + " (empty)");
        System.out.println(sorted(new int[]{7}, 0) + " (one element)");
    }
}
