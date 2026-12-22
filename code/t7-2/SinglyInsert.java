// [NOTE] insertFirst, insertLast and insert(val, index) on a singly linked list with head, tail and size.
public class SinglyInsert {

    private static class Node {
        private int value;
        private Node next;

        Node(int value) {
            this.value = value;
        }

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public void insertFirst(int val) {
        Node node = new Node(val);
        node.next = head;
        head = node;
        if (tail == null) {
            tail = head;
        }
        size++;
    }

    public void insertLast(int val) {
        if (tail == null) {          // [TIP] empty list: same as insertFirst
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
        tail.next = node;            // [WORK] old last node points to the new one
        tail = node;                 // [WORK] the new node is the tail
        size++;
    }

    public void insert(int val, int index) {
        if (index == 0) {
            insertFirst(val);
            return;
        }
        if (index == size) {
            insertLast(val);
            return;
        }
        Node temp = head;
        for (int i = 1; i < index; i++) {   // [WORK] stop on the node BEFORE the position
            temp = temp.next;
        }
        Node node = new Node(val, temp.next); // [WORK] new node points at the node that was at index
        temp.next = node;                     // [WORK] the node before it points to the new node
        size++;
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }

    public static void main(String[] args) {
        SinglyInsert list = new SinglyInsert();
        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);
        list.insertLast(99);
        list.display();
        list.insert(100, 3);         // [OUT] goes between 2 and 3
        list.display();
        list.insert(5, 0);
        list.insert(6, list.size);
        list.display();
        System.out.println("size = " + list.size);
    }
}
