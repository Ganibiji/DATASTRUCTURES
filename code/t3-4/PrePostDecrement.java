// [RECURSE] n-- vs --n when used as the argument of a recursive call.
public class PrePostDecrement {

    static int calls = 0;

    // [NOTE] Correct: --n decrements first, then passes the NEW value.
    static void good(int n) {
        if (n == 0) return;   // [BASE] base condition: stop recursing here
        System.out.print(n + " ");   // [WORK] work done at this level
        good(--n);   // [RECURSE] calls itself on a smaller problem
    }

    // [NOTE] Broken: n-- passes the OLD value, then decrements the local copy that nobody uses again.
    static void bad(int n) {
        calls++;
        if (n == 0 || calls > 5) return;      // [BASE] safety stop so the demo terminates
        System.out.print(n + " ");   // [WORK] work done at this level
        bad(n--);                              // [TIP] same as bad(n) -> never makes progress
    }

    public static void main(String[] args) {
        good(5);
        System.out.println();
        bad(5);
        System.out.println();
        int a = 5;
        int b = a--;      // [NOTE] b gets 5, then a becomes 4
        int c = --a;      // [NOTE] a becomes 3, then c gets 3
        System.out.println("a=" + a + " b=" + b + " c=" + c);
    }
}
