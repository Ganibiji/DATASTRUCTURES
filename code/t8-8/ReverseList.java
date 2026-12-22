public class ReverseList {
    static class Node { int val; Node next; Node(int v) { val = v; } Node(int v, Node n) { val = v; next = n; } }
    static Node of(int... a) { Node h = null; for (int i = a.length - 1; i >= 0; i--) h = new Node(a[i], h); return h; }
    static String str(Node n) { StringBuilder s = new StringBuilder(); for (; n != null; n = n.next) s.append(n.val).append(" -> "); return s.append("END").toString(); }

    static Node reverseIterative(Node head) {
        Node prev = null, present = head;
        while (present != null) {
            Node next = present.next;
            present.next = prev;
            prev = present;
            present = next;
        }
        return prev;
    }

    static Node reverseRecursive(Node node) {
        if (node == null || node.next == null) return node;
        Node newHead = reverseRecursive(node.next);
        node.next.next = node;
        node.next = null;
        return newHead;
    }

    public static void main(String[] args) {
        System.out.println(str(reverseIterative(of(5, 4, 3, 2, 1))));
        System.out.println(str(reverseRecursive(of(5, 4, 3, 2, 1))));
        System.out.println(str(reverseIterative(of())));
    }
}
