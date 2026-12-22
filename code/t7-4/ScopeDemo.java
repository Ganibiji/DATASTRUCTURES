// [NOTE] A Node variable is only a reference. Moving it does not change the list; changing what it points at does.
public class ScopeDemo {

    private static class Node {
        int value;
        Node next;

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    static void show(Node start) {
        for (Node n = start; n != null; n = n.next) {
            System.out.print(n.value + " -> ");
        }
        System.out.println("END");
    }

    public static void main(String[] args) {
        Node head = new Node(3, new Node(5, new Node(1, new Node(9, null))));
        show(head);

        Node node = head;                // [WORK] a second name for the first node
        node = node.next;                // [OUT] moving 'node' does not touch the list
        node = node.next;
        System.out.println("node now at " + node.value + ", head still at " + head.value);
        show(head);

        node.value = 77;                 // [WORK] changing the node that 'node' points at changes the list
        show(head);

        node = null;                     // [TIP] assigning to the variable never edits the list
        show(head);

        Node cur = head;                 // [TIP] the display loop must use a copy, never head itself
        int steps = 0;
        while (cur != null) {
            cur = cur.next;
            steps++;
        }
        System.out.println("walked " + steps + " nodes, head is still " + head.value);
    }
}
