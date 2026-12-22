// [NOTE] A singly linked list: a Node holds a value and a reference to the next Node.
public class SinglyBasics {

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
        Node node = new Node(val);   // [WORK] new node, next is null for now
        node.next = head;            // [WORK] point it at the old first node
        head = node;                 // [WORK] it becomes the new head

        if (tail == null) {          // [TIP] list was empty: the one node is also the tail
            tail = head;
        }
        size += 1;
    }

    public void display() {
        Node temp = head;            // [TIP] walk with a copy; moving head itself would lose the list
        while (temp != null) {
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }

    public static void main(String[] args) {
        SinglyBasics list = new SinglyBasics();
        list.display();              // [OUT] empty list prints just END
        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);
        list.display();
        System.out.println("size = " + list.size + ", head = " + list.head.value + ", tail = " + list.tail.value);
    }
}
