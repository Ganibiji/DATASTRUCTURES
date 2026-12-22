// [NOTE] A number is a palindrome if it equals its reverse.
public class Palindrome {

    static int rev(int n, int acc) {
        if (n == 0) return acc;   // [BASE] base condition: stop recursing here
        return rev(n / 10, acc * 10 + n % 10);   // [RECURSE] calls itself on a smaller problem
    }

    // [RECURSE] Course idea: palin(n) = (n == rev(n))
    static boolean palin(int n) {
        return n == rev(n, 0);
    }

    // [NOTE] Slide rec-065 idea in string form: compare s and e pointers moving inward.
    static boolean palinStr(String s, int lo, int hi) {
        if (lo >= hi) return true;   // [BASE] base condition: stop recursing here
        if (s.charAt(lo) != s.charAt(hi)) return false;
        return palinStr(s, lo + 1, hi - 1);   // [RECURSE] calls itself on a smaller problem
    }

    public static void main(String[] args) {
        int[] tests = {1, 12321, 1221, 123, 10, 0};
        for (int n : tests) {
            System.out.println(n + " -> " + palin(n) + " / " + palinStr(String.valueOf(n), 0, String.valueOf(n).length() - 1));
        }
    }
}
