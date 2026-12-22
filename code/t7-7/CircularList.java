// [NOTE] Circular singly linked list: the tail's next points back to the head.
public class CircularList {

    private static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    private Node head;
    private Node tail;

    public void insert(int val) {
        Node node = new Node(val);
        if (head == null) {          // [TIP] first node: head and tail are the same, and it points to itself
            head = node;
            tail = node;
            node.next = node;
            return;
        }
        tail.next = node;            // [WORK] old tail points to the new node
        node.next = head;            // [WORK] new node closes the circle
        tail = node;
    }

    public void display() {
        Node node = head;
        if (head != null) {
            do {                     // [WORK] do-while: a circle has no null to stop at
                System.out.print(node.val + " -> ");
                node = node.next;
            } while (node != head);
        }
        System.out.println("HEAD");
    }

    public void delete(int val) {
        Node node = head;
        if (node == null) {
            return;
        }
        if (head == tail && head.val == val) {   // [TIP] only one node: the list becomes empty
            head = null;
            tail = null;
            return;
        }
        if (node.val == val) {       // [WORK] deleting the head
            head = head.next;
            tail.next = head;
            return;
        }
        do {
            Node n = node.next;
            if (n.val == val) {
                node.next = n.next;  // [WORK] skip over the node
                if (n == tail) {     // [TIP] the course code misses this: the tail itself was removed
                    tail = node;
                }
                break;
            }
            node = node.next;
        } while (node != head);
    }

    public static void main(String[] args) {
        CircularList list = new CircularList();
        list.insert(23);
        list.insert(3);
        list.insert(19);
        list.insert(75);
        list.display();
        list.delete(19);
        list.display();
        list.delete(23);             // [OUT] delete the head
        list.display();
        list.delete(75);             // [OUT] delete the tail
        list.insert(8);
        list.display();
        list.delete(3);
        list.delete(8);
        list.display();
    }
}
