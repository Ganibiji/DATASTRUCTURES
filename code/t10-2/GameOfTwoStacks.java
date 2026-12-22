import java.util.*;

public class GameOfTwoStacks {
    // the course code, unchanged in logic
    static int course(int x, int[] a, int[] b) { return course(x, a, b, 0, 0) - 1; }
    private static int course(int x, int[] a, int[] b, int sum, int count) {
        if (sum > x) return count;
        if (a.length == 0 || b.length == 0) return count;
        int ans1 = course(x, Arrays.copyOfRange(a, 1, a.length), b, sum + a[0], count + 1);
        int ans2 = course(x, a, Arrays.copyOfRange(b, 1, b.length), sum + a[0], count + 1);
        return Math.max(ans1, ans2);
    }

    // corrected recursion: indexes instead of array copies
    static int fixed(int x, int[] a, int[] b, int i, int j, int sum) {
        int best = i + j;
        if (i < a.length && sum + a[i] <= x) best = Math.max(best, fixed(x, a, b, i + 1, j, sum + a[i]));
        if (j < b.length && sum + b[j] <= x) best = Math.max(best, fixed(x, a, b, i, j + 1, sum + b[j]));
        return best;
    }

    // O(n + m): take as many from a as possible, then trade them for items of b
    static int fast(int x, int[] a, int[] b) {
        int i = 0, sum = 0;
        while (i < a.length && sum + a[i] <= x) sum += a[i++];
        int best = i;
        for (int j = 0; j < b.length; j++) {
            sum += b[j];
            while (sum > x && i > 0) sum -= a[--i];
            if (sum > x) break;
            best = Math.max(best, i + j + 1);
        }
        return best;
    }

    static void show(int x, int[] a, int[] b) {
        System.out.println("x=" + x + " a=" + Arrays.toString(a) + " b=" + Arrays.toString(b)
            + " -> course=" + course(x, a, b) + " fixed=" + fixed(x, a, b, 0, 0, 0) + " fast=" + fast(x, a, b));
    }

    public static void main(String[] args) {
        show(10, new int[]{4, 2, 4, 6, 1}, new int[]{2, 1, 8, 5});
        show(3, new int[]{5}, new int[]{1, 1, 1});
        show(10, new int[]{1, 1}, new int[]{});
    }
}
