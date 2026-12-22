import java.util.ArrayList;

// [RECURSE] Three ways to collect all indices of a target recursively.
public class FindAll {

    // [NOTE] 1) Pass the list down as an argument. Every call sees the SAME object.
    static ArrayList<Integer> findAllIndex(int[] arr, int target, int index, ArrayList<Integer> list) {
        if (index == arr.length) {   // [BASE] base condition: stop recursing here
            return list;
        }
        if (arr[index] == target) {
            list.add(index);
        }
        return findAllIndex(arr, target, index + 1, list);   // [RECURSE] calls itself on a smaller problem
    }

    // [TIP] 2) Do not take the list in the arguments: every call makes its OWN list and
    // [RECURSE] adds the answers that came back from the calls below.
    static ArrayList<Integer> findAllIndex2(int[] arr, int target, int index) {
        ArrayList<Integer> list = new ArrayList<>();      // [NOTE] new list per call
        if (index == arr.length) {   // [BASE] base condition: stop recursing here
            return list;
        }
        // [NOTE] this will contain the answer for this function call only
        if (arr[index] == target) {
            list.add(index);
        }
        ArrayList<Integer> ansFromBelowCalls = findAllIndex2(arr, target, index + 1);   // [RECURSE] calls itself on a smaller problem
        list.addAll(ansFromBelowCalls);
        return list;
    }

    // [BASE] 3) Added: build the list on the way back (no wasted empty lists).
    static ArrayList<Integer> findAllIndex3(int[] arr, int target, int index) {
        if (index == arr.length) return new ArrayList<>();   // [BASE] base condition: stop recursing here
        ArrayList<Integer> below = findAllIndex3(arr, target, index + 1);   // [RECURSE] calls itself on a smaller problem
        if (arr[index] == target) below.add(0, index);    // [NOTE] keep ascending order
        return below;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 4, 8};
        System.out.println(findAllIndex(arr, 4, 0, new ArrayList<>()));
        System.out.println(findAllIndex2(arr, 4, 0));
        System.out.println(findAllIndex3(arr, 4, 0));
        System.out.println(findAllIndex2(arr, 7, 0) + " (not present)");

        // [NOTE] Why a fresh list per top-level call matters:
        ArrayList<Integer> shared = new ArrayList<>();
        findAllIndex(arr, 4, 0, shared);
        findAllIndex(arr, 4, 0, shared);          // [TIP] reuse by mistake
        System.out.println(shared + " (list reused by mistake)");
    }
}
