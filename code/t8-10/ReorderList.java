public class ReorderList {
    static class Node { int val; Node next; Node(int v) { val = v; } Node(int v, Node n) { val = v; next = n; } }
    static Node of(int... a) { Node h = null; for (int i = a.length - 1; i >= 0; i--) h = new Node(a[i], h); return h; }
    static String str(Node n) { StringBuilder s = new StringBuilder(); for (; n != null; n = n.next) s.append(n.val).append(" -> "); return s.append("END").toString(); }

    static Node reverse(Node head) {
        Node prev = null;
        while (head != null) { Node next = head.next; head.next = prev; prev = head; head = next; }
        return prev;
    }

    static void reorder(Node head) {
        if (head == null || head.next == null) return;
        Node s = head, f = head;
        while (f != null && f.next != null) { s = s.next; f = f.next.next; }
        Node hs = reverse(s), hf = head;
        while (hf != null && hs != null) {
            Node temp = hf.next; hf.next = hs; hf = temp;
            temp = hs.next; hs.next = hf; hs = temp;
        }
        if (hf != null) hf.next = null;
    }

    public static void main(String[] args) {
        Node a = of(1, 2, 3, 4, 5, 6, 7);
        reorder(a);
        System.out.println(str(a));
        Node b = of(1, 2, 3, 4);
        reorder(b);
        System.out.println(str(b));
    }
}
