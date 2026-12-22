// [NOTE] A doubly linked list: every Node has next AND prev, so you can walk both ways.
public class DoublyBasics {

    private static class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.val = val;
        }

        Node(int val, Node next, Node prev) {
            this.val = val;
            this.next = next;
            this.prev = prev;
        }
    }

    private Node head;

    public void insertFirst(int val) {
        Node node = new Node(val);
        node.next = head;            // [WORK] new node points forward at the old head
        node.prev = null;            // [WORK] nothing before the first node
        if (head != null) {          // [TIP] check for null: the list may be empty
            head.prev = node;        // [WORK] old head points back at the new node
        }
        head = node;
    }

    public void display() {
        Node node = head;
        Node last = null;
        while (node != null) {
            System.out.print(node.val + " -> ");
            last = node;             // [WORK] remember the last node reached
            node = node.next;
        }
        System.out.println("END");

        System.out.println("Print in reverse");
        while (last != null) {       // [WORK] walk back using prev
            System.out.print(last.val + " -> ");
            last = last.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        DoublyBasics list = new DoublyBasics();
        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);
        list.display();
    }
}
