import java.util.*;

public class LargestRectangle {
    static int bruteForce(int[] h) {
        int best = 0;
        for (int i = 0; i < h.length; i++) {
            int low = h[i];
            for (int j = i; j < h.length; j++) {
                low = Math.min(low, h[j]);
                best = Math.max(best, low * (j - i + 1));
            }
        }
        return best;
    }

    // the stack holds indexes whose heights increase from bottom to top
    static int withStack(int[] h) {
        Deque<Integer> stack = new ArrayDeque<>();
        int best = 0;
        for (int i = 0; i <= h.length; i++) {
            int current = (i == h.length) ? 0 : h[i];
            while (!stack.isEmpty() && h[stack.peek()] > current) {
                int height = h[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                best = Math.max(best, height * width);
            }
            stack.push(i);
        }
        return best;
    }

    public static void main(String[] args) {
        int[] h = {2, 1, 5, 6, 2, 3};
        System.out.println("brute force: " + bruteForce(h));
        System.out.println("stack      : " + withStack(h));
    }
}
