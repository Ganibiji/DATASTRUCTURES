import java.util.ArrayList;

// [NOTE] Permutations of a string: insert the next character at every position of the answer built so far.
public class Permutations {

    // [NOTE] p = permutation built so far, up = characters not placed yet.
    static void permutations(String p, String up) {
        if (up.isEmpty()) {   // [BASE] base condition: stop recursing here
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        for (int i = 0; i <= p.length(); i++) {        // [NOTE] <= : the new char can also go at the very end
            String f = p.substring(0, i);
            String s = p.substring(i, p.length());
            permutations(f + ch + s, up.substring(1));   // [RECURSE] calls itself on a smaller problem
        }
    }

    // [NOTE] Same, but each call returns its list and the caller collects them with addAll.
    static ArrayList<String> permutationsList(String p, String up) {
        if (up.isEmpty()) {   // [BASE] base condition: stop recursing here
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);
        ArrayList<String> ans = new ArrayList<>();
        for (int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String s = p.substring(i, p.length());
            ans.addAll(permutationsList(f + ch + s, up.substring(1)));   // [RECURSE] calls itself on a smaller problem
        }
        return ans;
    }

    // [NOTE] Only count them: a leaf counts as 1, every other call adds the counts of its children.
    static int permutationsCount(String p, String up) {
        if (up.isEmpty()) {   // [BASE] base condition: stop recursing here
            return 1;
        }
        int count = 0;
        char ch = up.charAt(0);
        for (int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String s = p.substring(i, p.length());
            count = count + permutationsCount(f + ch + s, up.substring(1));   // [RECURSE] calls itself on a smaller problem
        }
        return count;
    }

    public static void main(String[] args) {
        permutations("", "abc");
        System.out.println(permutationsList("", "abc"));
        System.out.println(permutationsCount("", "abcd"));
        System.out.println(permutationsCount("", ""));
    }
}
