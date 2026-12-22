public class BubbleSortList {
    static class Node { int val; Node next; Node(int v) { val = v; } Node(int v, Node n) { val = v; next = n; } }
    static Node of(int... a) { Node h = null; for (int i = a.length - 1; i >= 0; i--) h = new Node(a[i], h); return h; }
    static String str(Node n) { StringBuilder s = new StringBuilder(); for (; n != null; n = n.next) s.append(n.val).append(" -> "); return s.append("END").toString(); }

    Node head, tail;
    int size;

    void add(int v) {
        Node n = new Node(v);
        if (head == null) head = n; else tail.next = n;
        tail = n; size++;
    }

    Node get(int i) { Node n = head; while (i-- > 0) n = n.next; return n; }

    void bubbleSort() { bubbleSort(size - 1, 0); }

    private void bubbleSort(int row, int col) {
        if (row <= 0) return;
        if (col < row) {
            Node first = get(col), second = get(col + 1);
            if (first.val > second.val) {
                if (first == head) head = second;
                else get(col - 1).next = second;
                first.next = second.next;
                second.next = first;
                if (second == tail) tail = first;   // separate check: also covers a 2-node list
            }
            bubbleSort(row, col + 1);
        } else {
            bubbleSort(row - 1, 0);
        }
    }

    public static void main(String[] args) {
        BubbleSortList list = new BubbleSortList();
        for (int i = 7; i > 0; i--) list.add(i);
        System.out.println(str(list.head));
        list.bubbleSort();
        System.out.println(str(list.head) + "   tail=" + list.tail.val);
        BubbleSortList two = new BubbleSortList();
        two.add(2); two.add(1);
        two.bubbleSort();
        System.out.println(str(two.head) + "   tail=" + two.tail.val);
    }
}
