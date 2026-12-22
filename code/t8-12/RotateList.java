public class RotateList {
    static class Node { int val; Node next; Node(int v) { val = v; } Node(int v, Node n) { val = v; next = n; } }
    static Node of(int... a) { Node h = null; for (int i = a.length - 1; i >= 0; i--) h = new Node(a[i], h); return h; }
    static String str(Node n) { StringBuilder s = new StringBuilder(); for (; n != null; n = n.next) s.append(n.val).append(" -> "); return s.append("END").toString(); }

    static Node rotateRight(Node head, int k) {
        if (k <= 0 || head == null || head.next == null) return head;
        Node last = head; int length = 1;
        while (last.next != null) { last = last.next; length++; }
        last.next = head;                         // make a ring
        int skip = length - (k % length);
        Node newLast = head;
        for (int i = 0; i < skip - 1; i++) newLast = newLast.next;
        head = newLast.next;
        newLast.next = null;                      // cut the ring
        return head;
    }

    public static void main(String[] args) {
        System.out.println(str(rotateRight(of(1, 2, 3, 4, 5), 2)));
        System.out.println(str(rotateRight(of(1, 2, 3, 4, 5, 6), 3)));
        System.out.println(str(rotateRight(of(0, 1, 2), 4)));
        System.out.println(str(rotateRight(of(1, 2, 3), 3)));
    }
}
