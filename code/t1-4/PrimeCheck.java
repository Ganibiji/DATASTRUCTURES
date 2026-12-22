// [NOTE] Prime check: the course's first flowchart version and the optimised sqrt version.
public class PrimeCheck {

    // [NOTE] Version 1 (flowchart): try every c from 2 to n-1.
    static String slow(int n) {
        if (n <= 1) return "neither prime nor composite";
        int c = 2;
        while (c < n) {
            if (n % c == 0) return "not prime";
            c++;
        }
        return "prime";
    }

    // [NOTE] Version 2 (optimised pseudocode): only try c while c*c <= n.
    static String fast(int n) {
        if (n <= 1) return "neither prime nor composite";
        int c = 2;
        while (c * c <= n) {           // [NOTE] c*c avoids calling Math.sqrt and floating point
            if (n % c == 0) return "not prime";
            c += 1;
        }
        return "prime";
    }

    public static void main(String[] args) {
        int[] tests = {-5, 0, 1, 2, 3, 4, 16, 17, 36, 97, 100};
        for (int n : tests) {
            System.out.println(n + ": " + fast(n) + (fast(n).equals(slow(n)) ? "" : "  MISMATCH"));
        }
        // [TIP] Edge case: a large prime finishes instantly with the sqrt version (about 31,600 steps).
        System.out.println(999_999_937 + ": " + fast(999_999_937));
    }
}
