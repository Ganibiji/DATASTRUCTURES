// [NOTE] Binary search in a sorted array that was rotated, e.g. {5,6,7,8,9,1,2,3}.
public class RotatedBinarySearch {

    static int search(int[] arr, int target, int s, int e) {
        if (s > e) {   // [BASE] base condition: stop recursing here
            return -1;
        }
        int m = s + (e - s) / 2;
        if (arr[m] == target) {
            return m;
        }

        if (arr[s] <= arr[m]) {                       // [NOTE] left half [s..m] is sorted
            if (target >= arr[s] && target <= arr[m]) {
                return search(arr, target, s, m - 1);     // [RECURSE] target lies inside the sorted left half
            } else {
                return search(arr, target, m + 1, e);   // [RECURSE] calls itself on a smaller problem
            }
        }

        // [NOTE] otherwise the right half [m..e] is sorted
        if (target >= arr[m] && target <= arr[e]) {
            return search(arr, target, m + 1, e);   // [RECURSE] calls itself on a smaller problem
        }
        return search(arr, target, s, m - 1);   // [RECURSE] calls itself on a smaller problem
    }

    public static void main(String[] args) {
        int[] arr = {5, 6, 7, 8, 9, 1, 2, 3};
        System.out.println(search(arr, 8, 0, arr.length - 1));    // [RECURSE] 3
        for (int v : arr) {                                       // [NOTE] every element must be found at its own index
            if (arr[search(arr, v, 0, arr.length - 1)] != v) System.out.println("BUG for " + v);
        }
        System.out.println(search(arr, 4, 0, arr.length - 1));    // [RECURSE] missing -> -1
        System.out.println(search(new int[]{3, 1}, 1, 0, 1));     // [RECURSE] tiny rotated array
        System.out.println(search(new int[]{1, 2, 3, 4}, 3, 0, 3)); // [RECURSE] not rotated at all
    }
}
