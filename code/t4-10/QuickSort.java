import java.util.Arrays;

// [NOTE] Quick sort with a middle pivot (as in the course): partition around the pivot, then sort both sides.
public class QuickSort {

    static void sort(int[] nums, int low, int hi) {
        if (low >= hi) {                         // [NOTE] 0 or 1 element: already sorted
            return;
        }

        int s = low;
        int e = hi;
        int m = s + (e - s) / 2;
        int pivot = nums[m];

        while (s <= e) {
            // [NOTE] also a reason why if it is already sorted it will not swap
            while (nums[s] < pivot) {
                s++;                             // [NOTE] left element is on the correct side
            }
            while (nums[e] > pivot) {
                e--;                             // [NOTE] right element is on the correct side
            }

            if (s <= e) {
                int temp = nums[s];
                nums[s] = nums[e];
                nums[e] = temp;
                s++;
                e--;
            }
        }

        // [NOTE] now my pivot is at the correct index, please sort the two halves now
        sort(nums, low, e);   // [RECURSE] calls itself on a smaller problem
        sort(nums, s, hi);   // [RECURSE] calls itself on a smaller problem
    }

    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        sort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));

        int[] arr2 = {10, 80, 30, 90, 40, 50, 70};      // [NOTE] the example drawn on the slide
        sort(arr2, 0, arr2.length - 1);
        System.out.println(Arrays.toString(arr2));

        int[] dups = {3, 1, 3, 3, 2, 1, 3};
        sort(dups, 0, dups.length - 1);
        System.out.println(Arrays.toString(dups));

        int[] one = {1};
        sort(one, 0, 0);
        System.out.println(Arrays.toString(one));
        int[] empty = {};
        sort(empty, 0, empty.length - 1);                // [RECURSE] low=0, hi=-1 -> returns immediately
        System.out.println(Arrays.toString(empty));
    }
}
