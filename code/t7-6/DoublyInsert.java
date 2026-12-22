// [NOTE] Doubly linked list: insertFirst, insertLast, find and insert after a given value.
public class DoublyInsert {

    private static class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.val = val;
        }
    }

    private Node head;

    public void insertFirst(int val) {
        Node node = new Node(val);
        node.next = head;
        if (head != null) {
            head.prev = node;
        }
        head = node;
    }

    public void insertLast(int val) {
        Node node = new Node(val);
        node.next = null;            // [WORK] the new node will be last
        if (head == null) {          // [TIP] empty list: the new node is the whole list
            node.prev = null;
            head = node;
            return;
        }
        Node last = head;
        while (last.next != null) {  // [WORK] walk to the last node
            last = last.next;
        }
        last.next = node;            // [WORK] old last points forward
        node.prev = last;            // [WORK] new node points back
    }

    public Node find(int value) {
        Node node = head;
        while (node != null) {
            if (node.val == value) {
                return node;
            }
            node = node.next;
        }
        return null;
    }

    public void insert(int after, int val) {
        Node p = find(after);
        if (p == null) {
            System.out.println("does not exist");
            return;
        }
        Node node = new Node(val);
        node.next = p.next;          // [WORK] 1: new node takes over p's forward link
        p.next = node;               // [WORK] 2: p points forward at the new node
        node.prev = p;               // [WORK] 3: new node points back at p
        if (node.next != null) {     // [TIP] node.next may be null when inserting after the last node
            node.next.prev = node;   // [WORK] 4: the node after must point back at the new node
        }
    }

    public void display() {
        Node node = head;
        while (node != null) {
            System.out.print(node.val + " -> ");
            node = node.next;
        }
        System.out.println("END");
    }

    public static void main(String[] args) {
        DoublyInsert list = new DoublyInsert();
        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);
        list.insertLast(99);
        list.insert(8, 65);
        list.display();
        list.insert(99, 1);          // [OUT] inserting after the last node
        list.insert(500, 4);         // [OUT] value not in the list
        list.display();
        Node n = list.find(65);
        System.out.println("65 has prev " + n.prev.val + " and next " + n.next.val);
    }
}
