import java.util.ArrayList;

// [RECURSE] Linear search with recursion: does it exist? where is it first? where is it last? where is it everywhere?
public class LinearSearchRec {

    // [NOTE] exists?  (check this element OR the rest)
    static boolean find(int[] arr, int target, int index) {
        if (index == arr.length) {   // [BASE] base condition: stop recursing here
            return false;                       // [NOTE] ran off the end: not found
        }
        return arr[index] == target || find(arr, target, index + 1);   // [RECURSE] calls itself on a smaller problem
    }

    // [NOTE] first index
    static int findIndex(int[] arr, int target, int index) {
        if (index == arr.length) return -1;   // [BASE] base condition: stop recursing here
        if (arr[index] == target) {
            return index;
        } else {
            return findIndex(arr, target, index + 1);   // [RECURSE] calls itself on a smaller problem
        }
    }

    // [NOTE] last index: search from the end
    static int findIndexLast(int[] arr, int target, int index) {
        if (index == -1) return -1;   // [BASE] base condition: stop recursing here
        if (arr[index] == target) {
            return index;
        } else {
            return findIndexLast(arr, target, index - 1);   // [RECURSE] calls itself on a smaller problem
        }
    }

    // [NOTE] all indices: a static list that every call adds to
    static ArrayList<Integer> list = new ArrayList<>();
    static void findAllIndex(int[] arr, int target, int index) {
        if (index == arr.length) {   // [BASE] base condition: stop recursing here
            return;
        }
        if (arr[index] == target) {
            list.add(index);
        }
        findAllIndex(arr, target, index + 1);   // [RECURSE] calls itself on a smaller problem
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 4, 4, 5};
        System.out.println(find(arr, 4, 0));
        System.out.println(findIndex(arr, 4, 0));
        System.out.println(findIndexLast(arr, 4, arr.length - 1));
        findAllIndex(arr, 4, 0);
        System.out.println(list);
        System.out.println(find(arr, 9, 0) + " " + findIndex(arr, 9, 0) + " " + findIndexLast(arr, 9, arr.length - 1));
        System.out.println(find(new int[]{}, 1, 0));
    }
}
