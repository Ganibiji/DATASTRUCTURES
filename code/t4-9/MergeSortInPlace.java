import java.util.Arrays;

// [TIP] Merge sort that sorts inside the original array using index ranges [s, e) instead of copying sub-arrays.
public class MergeSortInPlace {

    static void mergeSortInPlace(int[] arr, int s, int e) {
        if (e - s == 1) {                    // [NOTE] a range with one element is sorted
            return;
        }
        int mid = (s + e) / 2;
        mergeSortInPlace(arr, s, mid);   // [RECURSE] calls itself on a smaller problem
        mergeSortInPlace(arr, mid, e);   // [RECURSE] calls itself on a smaller problem
        mergeInPlace(arr, s, mid, e);        // [NOTE] void method: no 'return' of a value
    }

    private static void mergeInPlace(int[] arr, int s, int m, int e) {
        int[] mix = new int[e - s];          // [NOTE] temporary buffer for this range only

        int i = s;
        int j = m;
        int k = 0;
        while (i < m && j < e) {
            if (arr[i] < arr[j]) {
                mix[k] = arr[i];
                i++;
            } else {
                mix[k] = arr[j];
                j++;
            }
            k++;
        }
        // [NOTE] copy the remaining elements
        while (i < m) {
            mix[k] = arr[i];
            i++;
            k++;
        }
        while (j < e) {
            mix[k] = arr[j];
            j++;
            k++;
        }
        // [NOTE] write the merged result back into arr
        for (int l = 0; l < mix.length; l++) {
            arr[s + l] = mix[l];
        }
    }

    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        mergeSortInPlace(arr, 0, arr.length);
        System.out.println(Arrays.toString(arr));

        int[] arr2 = {8, 3, 4, 12, 5, 6};
        mergeSortInPlace(arr2, 0, arr2.length);
        System.out.println(Arrays.toString(arr2));

        int[] part = {9, 8, 7, 6, 5, 4};
        mergeSortInPlace(part, 1, 5);        // [RECURSE] sort only indices 1..4
        System.out.println(Arrays.toString(part));
    }
}
