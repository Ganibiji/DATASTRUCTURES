public class ReverseBetweenAndPalindrome {
    static class Node { int val; Node next; Node(int v) { val = v; } Node(int v, Node n) { val = v; next = n; } }
    static Node of(int... a) { Node h = null; for (int i = a.length - 1; i >= 0; i--) h = new Node(a[i], h); return h; }
    static String str(Node n) { StringBuilder s = new StringBuilder(); for (; n != null; n = n.next) s.append(n.val).append(" -> "); return s.append("END").toString(); }

    static Node reverseBetween(Node head, int left, int right) {
        if (left == right) return head;
        Node current = head, prev = null;
        for (int i = 0; current != null && i < left - 1; i++) { prev = current; current = current.next; }
        Node last = prev, newEnd = current;
        for (int i = 0; current != null && i < right - left + 1; i++) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        if (last != null) last.next = prev; else head = prev;
        newEnd.next = current;
        return head;
    }

    static Node reverse(Node head) {
        Node prev = null;
        while (head != null) { Node next = head.next; head.next = prev; prev = head; head = next; }
        return prev;
    }

    static boolean isPalindrome(Node head) {
        Node s = head, f = head;
        while (f != null && f.next != null) { s = s.next; f = f.next.next; }
        Node second = reverse(s), keep = second;
        while (head != null && second != null && head.val == second.val) { head = head.next; second = second.next; }
        boolean result = head == null || second == null;
        reverse(keep);                 // put the list back
        return result;
    }

    public static void main(String[] args) {
        System.out.println(str(reverseBetween(of(1, 2, 3, 4, 5), 2, 4)));
        Node p = of(1, 2, 3, 2, 1);
        System.out.println(isPalindrome(p) + "  restored: " + str(p));
        System.out.println(isPalindrome(of(1, 2)));
    }
}
