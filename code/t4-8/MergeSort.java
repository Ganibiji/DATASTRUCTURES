import java.util.Arrays;

// [RECURSE] Merge sort: divide into two halves, sort each recursively, merge the two sorted halves.
public class MergeSort {

    static int[] mergeSort(int[] arr) {
        if (arr.length == 1) {                         // [BASE] base condition: one element is sorted
            return arr;
        }
        int mid = arr.length / 2;
        int[] left = mergeSort(Arrays.copyOfRange(arr, 0, mid));   // [RECURSE] calls itself on a smaller problem
        int[] right = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));   // [RECURSE] calls itself on a smaller problem
        return merge(left, right);
    }

    private static int[] merge(int[] first, int[] second) {
        int[] mix = new int[first.length + second.length];
        int i = 0, j = 0, k = 0;

        while (i < first.length && j < second.length) {
            if (first[i] < second[j]) {
                mix[k] = first[i];
                i++;
            } else {
                mix[k] = second[j];
                j++;
            }
            k++;
        }

        // [NOTE] it may be possible that one of the arrays is not complete: copy the remaining elements
        while (i < first.length) {
            mix[k] = first[i];
            i++;
            k++;
        }
        while (j < second.length) {
            mix[k] = second[j];
            j++;
            k++;
        }
        return mix;
    }

    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        arr = mergeSort(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(mergeSort(new int[]{8, 3, 4, 12, 5, 6})));
        System.out.println(Arrays.toString(merge(new int[]{3, 5, 9, 19, 32}, new int[]{4, 6, 8})));
        System.out.println(Arrays.toString(mergeSort(new int[]{2, 2, 1, 1})));
        System.out.println(Arrays.toString(mergeSort(new int[]{7})));
        // [TIP] mergeSort(new int[]{}) would recurse forever: an empty array never reaches length 1 (see Corrections).
    }
}
