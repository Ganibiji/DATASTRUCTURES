public class CycleQuestions {
    static class Node { int val; Node next; Node(int v) { val = v; } Node(int v, Node n) { val = v; next = n; } }
    static Node of(int... a) { Node h = null; for (int i = a.length - 1; i >= 0; i--) h = new Node(a[i], h); return h; }
    static String str(Node n) { StringBuilder s = new StringBuilder(); for (; n != null; n = n.next) s.append(n.val).append(" -> "); return s.append("END").toString(); }

    static Node meetingNode(Node head) {
        Node fast = head, slow = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow) return slow;
        }
        return null;
    }

    static int cycleLength(Node head) {
        Node meet = meetingNode(head);
        if (meet == null) return 0;
        Node t = meet; int len = 0;
        do { t = t.next; len++; } while (t != meet);
        return len;
    }

    static Node cycleStart(Node head) {
        int len = cycleLength(head);
        if (len == 0) return null;
        Node f = head, s = head;
        while (len-- > 0) s = s.next;
        while (f != s) { f = f.next; s = s.next; }
        return s;
    }

    public static void main(String[] args) {
        Node head = of(1, 2, 3, 4, 5, 6, 7, 8);
        System.out.println("cycle before linking: " + (meetingNode(head) != null));
        Node four = head, last = head;
        for (int i = 0; i < 3; i++) four = four.next;
        while (last.next != null) last = last.next;
        last.next = four;                        // 8 -> 4
        System.out.println("cycle after linking : " + (meetingNode(head) != null));
        System.out.println("cycle length        : " + cycleLength(head));
        System.out.println("cycle starts at     : " + cycleStart(head).val);
    }
}
