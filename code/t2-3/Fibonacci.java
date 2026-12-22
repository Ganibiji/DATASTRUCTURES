import java.util.HashMap;
import java.util.Map;

// [RECURSE] Fibonacci: the course's recursive version, a call counter, and a memoised version.
public class Fibonacci {

    static long calls = 0;

    // [BASE] From the course: fibo(n) = fibo(n-1) + fibo(n-2), base: fibo(0)=0, fibo(1)=1
    static int fibo(int n) {
        calls++;
        if (n < 2) {               // [BASE] base condition (answers we already know)
            return n;
        }
        return fibo(n - 1) + fibo(n - 2);   // [RECURSE] calls itself on a smaller problem
    }

    // [NOTE] Added: memoisation stores answers already computed, so each n is solved once.
    static long fiboMemo(int n, Map<Integer, Long> memo) {
        if (n < 2) return n;   // [BASE] base condition: stop recursing here
        if (memo.containsKey(n)) return memo.get(n);
        long v = fiboMemo(n - 1, memo) + fiboMemo(n - 2, memo);   // [RECURSE] calls itself on a smaller problem
        memo.put(n, v);
        return v;
    }

    public static void main(String[] args) {
        for (int i = 0; i <= 10; i++) {
            System.out.print(fibo(i) + " ");
        }
        System.out.println();

        calls = 0;
        System.out.println("fibo(7) = " + fibo(7));
        System.out.println("calls for fibo(7) = " + calls);   // [RECURSE] the size of the recursion tree

        calls = 0;
        fibo(5);
        System.out.println("calls for fibo(5) = " + calls);

        System.out.println("fiboMemo(50) = " + fiboMemo(50, new HashMap<>()));
        // [RECURSE] fibo(50) with plain recursion would need ~40 billion calls.
    }
}
