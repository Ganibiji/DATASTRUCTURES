// [NOTE] Sum and product of digits: F(N) = F(N/10) + N%10   and   F(N) = (N%10) * F(N/10)
public class DigitOps {

    static int sum(int n) {
        if (n == 0) {                       // [NOTE] no digits left
            return 0;
        }
        return (n % 10) + sum(n / 10);      // [RECURSE] last digit + sum of the rest
    }

    static int prod(int n) {
        if (n % 10 == n) {                  // [BASE] single digit: stop (avoids multiplying by 0 from n/10 == 0)
            return n;
        }
        return (n % 10) * prod(n / 10);   // [RECURSE] calls itself on a smaller problem
    }

    public static void main(String[] args) {
        System.out.println("sum(1342)  = " + sum(1342));    // [RECURSE] 1+3+4+2
        System.out.println("prod(1342) = " + prod(1342));   // [RECURSE] 1*3*4*2
        System.out.println("sum(0)     = " + sum(0));
        System.out.println("prod(7)    = " + prod(7));
        System.out.println("prod(1002) = " + prod(1002));   // [RECURSE] a zero digit makes the product 0
    }
}
