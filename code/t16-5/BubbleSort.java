import java.util.Arrays;

public class BubbleSort {
    static void bubble(int[] arr) {
        boolean swapped;
        for (int i = 0; i < arr.length; i++) {
            swapped = false;
            // each pass pushes the largest remaining item to the end
            for (int j = 1; j < arr.length - i; j++) {
                if (arr[j] < arr[j - 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;   // no swap in a whole pass: already sorted
        }
    }
    public static void main(String[] args) {
        int[] a = {3, 1, 5, 4, 2};
        bubble(a);
        System.out.println(Arrays.toString(a));
        int[] sorted = {1, 2, 3, 4, 5};
        bubble(sorted);                         // one pass only
        System.out.println(Arrays.toString(sorted));
        int[] desc = {5, 4, 3, 2, 1};
        bubble(desc);
        System.out.println(Arrays.toString(desc));
    }
}
