import java.util.Arrays;

// [TIP] Bubble sort with recursion instead of two nested loops.
// [NOTE] r = how many elements are still unsorted (the last r+1 positions hold the biggest), c = current column.
public class BubbleSortRec {

    static void bubble(int[] arr, int r, int c) {
        if (r == 0) {                          // [BASE] outer loop finished
            return;
        }
        if (c < r) {                           // [NOTE] inner loop body
            if (arr[c] > arr[c + 1]) {
                // [NOTE] swap
                int temp = arr[c];
                arr[c] = arr[c + 1];
                arr[c + 1] = temp;
            }
            bubble(arr, r, c + 1);             // [RECURSE] inner loop: next column
        } else {
            bubble(arr, r - 1, 0);             // [RECURSE] inner loop ended: next pass over a shorter range
        }
    }

    public static void main(String[] args) {
        int[] arr = {4, 3, 2, 1};
        bubble(arr, arr.length - 1, 0);
        System.out.println(Arrays.toString(arr));

        int[] sorted = {1, 2, 3, 4, 5};
        bubble(sorted, sorted.length - 1, 0);
        System.out.println(Arrays.toString(sorted));

        int[] dup = {3, 1, 3, 2, 1};
        bubble(dup, dup.length - 1, 0);
        System.out.println(Arrays.toString(dup));

        int[] one = {9};
        bubble(one, 0, 0);
        System.out.println(Arrays.toString(one));
    }
}
