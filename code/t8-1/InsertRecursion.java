public class InsertRecursion {
    static class Node { int val; Node next; Node(int v) { val = v; } Node(int v, Node n) { val = v; next = n; } }
    static Node of(int... a) { Node h = null; for (int i = a.length - 1; i >= 0; i--) h = new Node(a[i], h); return h; }
    static String str(Node n) { StringBuilder s = new StringBuilder(); for (; n != null; n = n.next) s.append(n.val).append(" -> "); return s.append("END").toString(); }

    // returns the (possibly new) head of the sub-list starting at node
    static Node insertRec(Node node, int val, int index) {
        if (index == 0) return new Node(val, node);
        if (node == null) throw new IndexOutOfBoundsException("index past the end");
        node.next = insertRec(node.next, val, index - 1);
        return node;
    }

    public static void main(String[] args) {
        Node head = of(3, 5, 9, 1);
        head = insertRec(head, 7, 3);
        System.out.println(str(head));
        head = insertRec(head, 100, 0);
        System.out.println(str(head));
    }
}
