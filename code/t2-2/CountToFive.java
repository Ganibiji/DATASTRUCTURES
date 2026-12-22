// [BASE] Recursive version of "print 1 to 5", with a base condition, and what happens without one.
public class CountToFive {

    // [BASE] Course version: base condition prints 5 and returns.
    static void print(int n) {
        if (n == 5) {              // [BASE] base condition: stop making new calls
            System.out.println(5);
            return;
        }
        System.out.println(n);   // [WORK] work done at this level
        print(n + 1);              // [RECURSE] recursive call: a separate frame on the stack
    }

    // [TIP] The same function WITHOUT a base condition never stops.
    static int calls = 0;
    static void noBase(int n) {
        calls++;
        noBase(n + 1);   // [RECURSE] calls itself on a smaller problem
    }

    // [BASE] Slightly more general: stop at any limit.
    static void printUpTo(int n, int limit) {
        if (n > limit) return;     // [BASE] base condition expressed as "nothing left to do"
        System.out.println(n);   // [WORK] work done at this level
        printUpTo(n + 1, limit);   // [RECURSE] calls itself on a smaller problem
    }

    public static void main(String[] args) {
        print(1);
        System.out.println("--- printUpTo(3, 6) ---");
        printUpTo(3, 6);

        try {
            noBase(1);
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError caught; made many calls: " + (calls > 1000));
        }
    }
}
