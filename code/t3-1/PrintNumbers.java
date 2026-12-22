// [RECURSE] N down to 1, 1 up to N, and both ways, using only recursion.
public class PrintNumbers {

    // [RECURSE] N to 1: print BEFORE the recursive call.
    static void fun(int n) {
        if (n == 0) {              // [BASE] base condition
            return;
        }
        System.out.print(n + " ");   // [WORK] work done at this level
        fun(n - 1);   // [RECURSE] calls itself on a smaller problem
    }

    // [RECURSE] 1 to N: print AFTER the recursive call (while the stack unwinds).
    static void funRev(int n) {
        if (n == 0) {   // [BASE] base condition: stop recursing here
            return;
        }
        funRev(n - 1);   // [RECURSE] calls itself on a smaller problem
        System.out.print(n + " ");   // [WORK] work done at this level
    }

    // [OUT] Both: print before AND after the call.
    static void funBoth(int n) {
        if (n == 0) {   // [BASE] base condition: stop recursing here
            return;
        }
        System.out.print(n + " ");   // [WORK] work done at this level
        funBoth(n - 1);   // [RECURSE] calls itself on a smaller problem
        System.out.print(n + " ");   // [WORK] work done at this level
    }

    public static void main(String[] args) {
        fun(5);     System.out.println();
        funRev(5);  System.out.println();
        funBoth(5); System.out.println();
        fun(0);     System.out.println("(nothing printed for 0)");
    }
}
