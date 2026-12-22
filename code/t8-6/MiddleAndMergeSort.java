public class MiddleAndMergeSort {
    static class Node { int val; Node next; Node(int v) { val = v; } Node(int v, Node n) { val = v; next = n; } }
    static Node of(int... a) { Node h = null; for (int i = a.length - 1; i >= 0; i--) h = new Node(a[i], h); return h; }
    static String str(Node n) { StringBuilder s = new StringBuilder(); for (; n != null; n = n.next) s.append(n.val).append(" -> "); return s.append("END").toString(); }

    static Node middle(Node head) {
        Node s = head, f = head;
        while (f != null && f.next != null) { s = s.next; f = f.next.next; }
        return s;
    }

    // cuts the list before the middle and returns the second half
    static Node split(Node head) {
        Node midPrev = null;
        while (head != null && head.next != null) {
            midPrev = (midPrev == null) ? head : midPrev.next;
            head = head.next.next;
        }
        Node mid = midPrev.next;
        midPrev.next = null;
        return mid;
    }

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

    static Node sortList(Node head) {
        if (head == null || head.next == null) return head;
        Node mid = split(head);
        return merge(sortList(head), sortList(mid));
    }

    public static void main(String[] args) {
        System.out.println("middle of 1..5 : " + str(middle(of(1, 2, 3, 4, 5))));
        System.out.println("middle of 1..6 : " + str(middle(of(1, 2, 3, 4, 5, 6))));
        System.out.println("sorted         : " + str(sortList(of(4, 2, 1, 5, 3))));
    }
}
