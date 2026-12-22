public class RemoveDuplicates {
    static class Node { int val; Node next; Node(int v) { val = v; } Node(int v, Node n) { val = v; next = n; } }
    static Node of(int... a) { Node h = null; for (int i = a.length - 1; i >= 0; i--) h = new Node(a[i], h); return h; }
    static String str(Node n) { StringBuilder s = new StringBuilder(); for (; n != null; n = n.next) s.append(n.val).append(" -> "); return s.append("END").toString(); }

    static Node deleteDuplicates(Node head) {
        Node node = head;
        while (node != null && node.next != null) {   // node != null guards the empty list
            if (node.val == node.next.val) node.next = node.next.next;
            else node = node.next;
        }
        return head;
    }

    public static void main(String[] args) {
        System.out.println(str(deleteDuplicates(of(1, 1, 2, 3, 3, 3))));
        System.out.println(str(deleteDuplicates(of())));
    }
}
