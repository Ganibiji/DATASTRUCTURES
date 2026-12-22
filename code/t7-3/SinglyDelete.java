// [NOTE] Delete first, last and by index, plus get(index) and find(value), on a singly linked list.
public class SinglyDelete {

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
        if (tail == null) {
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
        tail.next = node;
        tail = node;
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
        Node temp = get(index - 1);
        temp.next = new Node(val, temp.next);
        size++;
    }

    public Node get(int index) {
        Node node = head;
        for (int i = 0; i < index; i++) {    // [WORK] move forward index times
            node = node.next;
        }
        return node;
    }

    public Node find(int value) {
        Node node = head;
        while (node != null) {
            if (node.value == value) {
                return node;
            }
            node = node.next;
        }
        return null;                          // [TIP] not found
    }

    public int deleteFirst() {
        int val = head.value;
        head = head.next;                    // [WORK] skip the first node
        if (head == null) {                  // [TIP] list became empty: tail must be cleared too
            tail = null;
        }
        size--;
        return val;
    }

    public int deleteLast() {
        if (size <= 1) {
            return deleteFirst();
        }
        Node secondLast = get(size - 2);
        int val = tail.value;
        tail = secondLast;                   // [WORK] the second last node becomes the tail
        tail.next = null;
        size--;                              // [TIP] the course code leaves this line out, so size would drift
        return val;
    }

    public int delete(int index) {
        if (index == 0) {
            return deleteFirst();
        }
        if (index == size - 1) {
            return deleteLast();
        }
        Node prev = get(index - 1);
        int val = prev.next.value;
        prev.next = prev.next.next;          // [WORK] unlink the node: the step missing in the first screenshot
        size--;                              // [TIP] also missing in the course code
        return val;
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
        SinglyDelete list = new SinglyDelete();
        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);
        list.insertLast(99);
        list.insert(100, 3);
        list.display();
        System.out.println(list.deleteFirst());
        list.display();
        System.out.println(list.deleteLast());
        list.display();
        System.out.println(list.delete(2));
        list.display();
        System.out.println("size = " + list.size);
        System.out.println("find(2) found: " + (list.find(2) != null) + ", find(42) found: " + (list.find(42) != null));
    }
}
