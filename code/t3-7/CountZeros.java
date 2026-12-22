// [NOTE] Count the zero digits of a number, carrying the count as an argument.
public class CountZeros {

    static int count(int n) {
        return helper(n, 0);
    }

    private static int helper(int n, int c) {
        if (n == 0) {                       // [BASE] all digits consumed: return the final count
            return c;
        }
        int rem = n % 10;
        if (rem == 0) {
            return helper(n / 10, c + 1);   // [RECURSE] found a zero
        }
        return helper(n / 10, c);   // [RECURSE] calls itself on a smaller problem
    }

    public static void main(String[] args) {
        System.out.println(count(30204));
        System.out.println(count(30210004));
        System.out.println(count(123));
        System.out.println(count(1000));
        System.out.println(count(0) + "  <- edge case: the number 0 has one zero digit, but this returns 0");
    }
}
