import java.math.BigInteger;

public class BigIntegerDemo {
    static BigInteger factorial(int n) {
        BigInteger ans = BigInteger.ONE;
        for (int i = 2; i <= n; i++) ans = ans.multiply(BigInteger.valueOf(i));
        return ans;
    }

    public static void main(String[] args) {
        BigInteger c = new BigInteger("2345678654325678976543256789");
        BigInteger x = new BigInteger("4536789765432567897654356789");
        System.out.println("add       " + c.add(x));
        System.out.println("subtract  " + c.subtract(x));
        System.out.println("multiply  " + c.multiply(x));
        System.out.println("divide    " + x.divide(c));
        System.out.println("remainder " + x.remainder(c));
        System.out.println("compare   " + c.compareTo(x));
        System.out.println("30!       " + factorial(30));
    }
}
