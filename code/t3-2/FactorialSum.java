// [NOTE] Factorial: f(n) = n * f(n-1), f(1) = 1.   Sum of first n: s(n) = n + s(n-1).
public class FactorialSum {

    static long fact(int n) {
        if (n <= 1) {                  // [BASE] base: 0! = 1! = 1
            return 1;
        }
        return n * fact(n - 1);        // [RECURSE] the multiplication happens AFTER the inner call returns
    }

    // [TIP] Course version used `n <= 1 -> return 1`, which gives sum(0) = 1 (wrong); base should be 0.
    static int sum(int n) {
        if (n <= 0) {   // [BASE] base condition: stop recursing here
            return 0;
        }
        return n + sum(n - 1);   // [RECURSE] calls itself on a smaller problem
    }

    public static void main(String[] args) {
        System.out.println("5! = " + fact(5));
        System.out.println("0! = " + fact(0));
        System.out.println("20! = " + fact(20));
        System.out.println("21! overflows long: " + fact(21));
        System.out.println("sum(5) = " + sum(5));
        System.out.println("sum(0) = " + sum(0));
    }
}
