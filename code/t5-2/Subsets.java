import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// [RECURSE] Subsets / subsequences: recursion with p (chosen so far) and up (not yet decided), then the iterative way.
public class Subsets {

    // [OUT] Print every subsequence of a String: for each character take it, or leave it.
    static void subseq(String p, String up) {
        if (up.isEmpty()) {   // [BASE] base condition: stop recursing here
            System.out.println("[" + p + "]");
            return;
        }
        char ch = up.charAt(0);
        subseq(p + ch, up.substring(1));      // [RECURSE] take
        subseq(p, up.substring(1));           // [RECURSE] leave
    }

    // [NOTE] Same idea, but a third call also takes the ASCII code of the character.
    static void subseqAscii(String p, String up) {
        if (up.isEmpty()) {   // [BASE] base condition: stop recursing here
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        subseqAscii(p + ch, up.substring(1));   // [RECURSE] calls itself on a smaller problem
        subseqAscii(p, up.substring(1));   // [RECURSE] calls itself on a smaller problem
        subseqAscii(p + (ch + 0), up.substring(1));   // [RECURSE] ch + 0 is an int: 'a' + 0 = 97
    }

    // [NOTE] Returning the answers: each call returns a list; combine the lists of the three branches.
    static ArrayList<String> subseqAsciiRet(String p, String up) {
        if (up.isEmpty()) {   // [BASE] base condition: stop recursing here
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);
        ArrayList<String> first = subseqAsciiRet(p + ch, up.substring(1));   // [RECURSE] calls itself on a smaller problem
        ArrayList<String> second = subseqAsciiRet(p, up.substring(1));   // [RECURSE] calls itself on a smaller problem
        ArrayList<String> third = subseqAsciiRet(p + (ch + 0), up.substring(1));   // [RECURSE] calls itself on a smaller problem
        first.addAll(second);
        first.addAll(third);
        return first;
    }

    // [NOTE] Iterative subsets: start with [[]]; for every number, copy every existing subset and add the number.
    static List<List<Integer>> subset(int[] arr) {
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        for (int num : arr) {
            int n = outer.size();                         // [NOTE] fix the size BEFORE adding new subsets
            for (int i = 0; i < n; i++) {
                List<Integer> internal = new ArrayList<>(outer.get(i));
                internal.add(num);
                outer.add(internal);
            }
        }
        return outer;
    }

    // [NOTE] Duplicates: sort first; a repeated number is only added to the subsets created in the previous step.
    static List<List<Integer>> subsetDuplicate(int[] arr) {
        Arrays.sort(arr);
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        int start = 0, end = 0;
        for (int i = 0; i < arr.length; i++) {
            start = 0;
            if (i > 0 && arr[i] == arr[i - 1]) {
                start = end + 1;                           // [NOTE] only the newly created subsets
            }
            end = outer.size() - 1;
            int n = outer.size();
            for (int j = start; j < n; j++) {
                List<Integer> internal = new ArrayList<>(outer.get(j));
                internal.add(arr[i]);
                outer.add(internal);
            }
        }
        return outer;
    }

    public static void main(String[] args) {
        System.out.println("char + 0 = " + ('a' + 0));
        subseq("", "abc");
        System.out.println("--- with ASCII (ab) ---");
        subseqAscii("", "ab");
        System.out.println(subseqAsciiRet("", "ab"));
        System.out.println("--- iterative subsets of {1,2,3} ---");
        for (List<Integer> list : subset(new int[]{1, 2, 3})) {
            System.out.println(list);
        }
        System.out.println("--- with duplicates {2,1,2} ---");
        for (List<Integer> list : subsetDuplicate(new int[]{2, 1, 2})) {
            System.out.println(list);
        }
    }
}
