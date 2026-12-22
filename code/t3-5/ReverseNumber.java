// [RECURSE] Three ways to reverse the digits of a number recursively.
public class ReverseNumber {

    // [NOTE] 1) Course: a static accumulator. sum = sum*10 + lastDigit.
    static int sum = 0;
    static void rev1(int n) {
        if (n == 0) return;   // [BASE] base condition: stop recursing here
        int rem = n % 10;
        sum = sum * 10 + rem;
        rev1(n / 10);   // [RECURSE] calls itself on a smaller problem
    }

    // [NOTE] 2) Course: no global; a helper carries the number of digits.
    static int rev2(int n) {
        int digits = (int) Math.log10(n) + 1;
        return helper(n, digits);
    }
    private static int helper(int n, int digits) {
        if (n % 10 == n) {   // [BASE] base condition: stop recursing here
            return n;
        }
        int rem = n % 10;
        return rem * (int) Math.pow(10, digits - 1) + helper(n / 10, digits - 1);   // [RECURSE] calls itself on a smaller problem
    }

    // [NOTE] 3) Added: pass the partial answer as an argument (accumulator style, no global).
    static int rev3(int n, int acc) {
        if (n == 0) return acc;   // [BASE] base condition: stop recursing here
        return rev3(n / 10, acc * 10 + n % 10);   // [RECURSE] calls itself on a smaller problem
    }

    public static void main(String[] args) {
        rev1(1234);
        System.out.println("rev1(1234) = " + sum);
        sum = 0;                                   // [NOTE] static state must be reset between uses!
        rev1(1200);
        System.out.println("rev1(1200) = " + sum);
        System.out.println("rev2(1234) = " + rev2(1234));
        System.out.println("rev2(1200) = " + rev2(1200));
        System.out.println("rev3(1234) = " + rev3(1234, 0));
        System.out.println("rev3(0)    = " + rev3(0, 0));
    }
}
