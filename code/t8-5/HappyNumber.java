public class HappyNumber {
    static class Node { int val; Node next; Node(int v) { val = v; } Node(int v, Node n) { val = v; next = n; } }
    static Node of(int... a) { Node h = null; for (int i = a.length - 1; i >= 0; i--) h = new Node(a[i], h); return h; }
    static String str(Node n) { StringBuilder s = new StringBuilder(); for (; n != null; n = n.next) s.append(n.val).append(" -> "); return s.append("END").toString(); }

    static int square(int n) {
        int ans = 0;
        while (n > 0) { int rem = n % 10; ans += rem * rem; n /= 10; }
        return ans;
    }

    static boolean isHappy(int n) {
        int slow = n, fast = n;
        do { slow = square(slow); fast = square(square(fast)); } while (slow != fast);
        return slow == 1;
    }

    public static void main(String[] args) {
        StringBuilder path = new StringBuilder("12:");
        int n = 12;
        for (int i = 0; i < 13; i++) { n = square(n); path.append(' ').append(n); }
        System.out.println(path);
        System.out.println("isHappy(12) = " + isHappy(12));
        System.out.println("isHappy(19) = " + isHappy(19));
    }
}
