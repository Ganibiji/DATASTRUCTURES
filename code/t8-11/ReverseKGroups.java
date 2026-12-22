public class ReverseKGroups {
    static class Node { int val; Node next; Node(int v) { val = v; } Node(int v, Node n) { val = v; next = n; } }
    static Node of(int... a) { Node h = null; for (int i = a.length - 1; i >= 0; i--) h = new Node(a[i], h); return h; }
    static String str(Node n) { StringBuilder s = new StringBuilder(); for (; n != null; n = n.next) s.append(n.val).append(" -> "); return s.append("END").toString(); }

    static boolean hasK(Node n, int k) {
        while (n != null && k > 0) { n = n.next; k--; }
        return k == 0;
    }

    // alternate = true: reverse k, skip k, reverse k, ...
    // full = true: a final group shorter than k is left as it is (LeetCode 25)
    static Node reverseGroups(Node head, int k, boolean alternate, boolean full) {
        if (k <= 1 || head == null) return head;
        Node current = head, prev = null;
        while (current != null) {
            if (full && !hasK(current, k)) break;
            Node last = prev, newEnd = current;
            for (int i = 0; current != null && i < k; i++) {
                Node next = current.next;
                current.next = prev;
                prev = current;
                current = next;
            }
            if (last != null) last.next = prev; else head = prev;
            newEnd.next = current;
            prev = newEnd;
            if (alternate)
                for (int i = 0; current != null && i < k; i++) { prev = current; current = current.next; }
        }
        return head;
    }

    public static void main(String[] args) {
        System.out.println("course, k=3    : " + str(reverseGroups(of(1,2,3,4,5,6,7,8), 3, false, false)));
        System.out.println("LeetCode 25    : " + str(reverseGroups(of(1,2,3,4,5,6,7,8), 3, false, true)));
        System.out.println("alternate, k=3 : " + str(reverseGroups(of(1,2,3,4,5,6,7,8,9), 3, true, false)));
    }
}
