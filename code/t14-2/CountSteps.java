public class CountSteps {
    // worst case: keep the larger half until nothing is left
    static int steps(long n) {
        int k = 0;
        while (n > 0) {
            n /= 2;
            k++;
        }
        return k;
    }

    public static void main(String[] args) {
        for (long n : new long[]{10, 1_000, 1_000_000, 1_000_000_000}) {
            System.out.println("n=" + n + "  linear: " + n + "  binary: " + steps(n));
        }
    }
}
