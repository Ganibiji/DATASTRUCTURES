public class MergeSorted {
    static class Node { int val; Node next; Node(int v) { val = v; } Node(int v, Node n) { val = v; next = n; } }
    static Node of(int... a) { Node h = null; for (int i = a.length - 1; i >= 0; i--) h = new Node(a[i], h); return h; }
    static String str(Node n) { StringBuilder s = new StringBuilder(); for (; n != null; n = n.next) s.append(n.val).append(" -> "); return s.append("END").toString(); }

    // splices the existing nodes together: O(n + m) time, O(1) extra space
    static Node merge(Node a, Node b) {
        Node dummy = new Node(0), tail = dummy;
        while (a != null && b != null) {
            if (a.val < b.val) { tail.next = a; a = a.next; }
            else { tail.next = b; b = b.next; }
            tail = tail.next;
        }
        tail.next = (a != null) ? a : b;
        return dummy.next;
    }

    public static void main(String[] args) {
        System.out.println(str(merge(of(1, 3, 5), of(1, 2, 9, 14))));
    }
}
