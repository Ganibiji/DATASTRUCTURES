// [RECURSE] Recursive binary search, with a trace so you can watch the variables s, m, e change per call.
public class BinarySearchRecursive {

    static int search(int[] arr, int target, int s, int e) {
        if (s > e) {                       // [BASE] base condition: empty range -> not found
            return -1;
        }
        int m = s + (e - s) / 2;           // [TIP] avoids overflow of (s + e) for huge arrays
        if (arr[m] == target) {
            return m;                      // [NOTE] found
        }
        if (target < arr[m]) {
            return search(arr, target, s, m - 1);   // [RECURSE] look in the left half
        }
        return search(arr, target, m + 1, e);       // [RECURSE] look in the right half
    }

    static int traced(int[] arr, int target, int s, int e, int level) {
        String pad = "  ".repeat(level);
        if (s > e) {   // [BASE] base condition: stop recursing here
            System.out.println(pad + "s=" + s + " e=" + e + " -> empty, return -1");
            return -1;
        }
        int m = s + (e - s) / 2;
        System.out.println(pad + "s=" + s + " m=" + m + " e=" + e + " arr[m]=" + arr[m]);   // [WORK] work done at this level
        if (arr[m] == target) return m;
        if (target < arr[m]) return traced(arr, target, s, m - 1, level + 1);   // [RECURSE] calls itself on a smaller problem
        return traced(arr, target, m + 1, e, level + 1);   // [RECURSE] calls itself on a smaller problem
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 55, 66, 78};
        int target = 4;
        System.out.println(search(arr, target, 0, arr.length - 1));   // [RECURSE] index 3
        System.out.println(search(arr, 78, 0, arr.length - 1));       // [RECURSE] last element
        System.out.println(search(arr, 1, 0, arr.length - 1));        // [RECURSE] first element
        System.out.println(search(arr, 5, 0, arr.length - 1));        // [RECURSE] missing
        System.out.println(search(new int[]{}, 5, 0, -1));            // [BASE] empty array
        traced(arr, 66, 0, arr.length - 1, 0);
    }
}
