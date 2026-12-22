import java.util.Arrays;

// [RECURSE] Selection sort with recursion: find the largest in [0, r) and swap it into position r-1.
public class SelectionSortRec {

    static void selection(int[] arr, int r, int c, int max) {
        if (r == 0) {   // [BASE] base condition: stop recursing here
            return;
        }
        if (c < r) {
            if (arr[c] > arr[max]) {
                selection(arr, r, c + 1, c);       // [RECURSE] c is the new index of the maximum
            } else {
                selection(arr, r, c + 1, max);   // [RECURSE] calls itself on a smaller problem
            }
        } else {
            // [BASE] pass finished: put the maximum at the end of the unsorted part
            int temp = arr[max];
            arr[max] = arr[r - 1];
            arr[r - 1] = temp;
            selection(arr, r - 1, 0, 0);   // [RECURSE] calls itself on a smaller problem
        }
    }

    public static void main(String[] args) {
        int[] arr = {4, 3, 2, 1};
        selection(arr, arr.length, 0, 0);
        System.out.println(Arrays.toString(arr));

        int[] arr2 = {5, 1, 4, 2, 8, 0, 2};
        selection(arr2, arr2.length, 0, 0);
        System.out.println(Arrays.toString(arr2));

        int[] empty = {};
        selection(empty, 0, 0, 0);
        System.out.println(Arrays.toString(empty));
    }
}
