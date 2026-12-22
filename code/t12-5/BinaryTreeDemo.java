import java.util.Scanner;

public class BinaryTreeDemo {
    static class Node { int value; Node left, right; Node(int v) { value = v; } }

    static void populate(Scanner in, Node node) {
        if (in.nextBoolean()) {                      // is there a left child?
            node.left = new Node(in.nextInt());
            populate(in, node.left);
        }
        if (in.nextBoolean()) {                      // is there a right child?
            node.right = new Node(in.nextInt());
            populate(in, node.right);
        }
    }

    static void display(Node n, String indent) {
        if (n == null) return;
        System.out.println(indent + n.value);
        display(n.left, indent + "    ");
        display(n.right, indent + "    ");
    }

    static void prettyDisplay(Node n, int level) {
        if (n == null) return;
        prettyDisplay(n.right, level + 1);
        if (level != 0) {
            for (int i = 0; i < level - 1; i++) System.out.print("|       ");
            System.out.println("|------>" + n.value);
        } else {
            System.out.println(n.value);
        }
        prettyDisplay(n.left, level + 1);
    }

    public static void main(String[] args) {
        // same answers as typed in the lecture, fed from a String instead of the keyboard
        Scanner in = new Scanner("15 true 6 true 8 false true 10 false false true 14 false false true 9 false false");
        Node root = new Node(in.nextInt());
        populate(in, root);
        display(root, "");
        System.out.println();
        prettyDisplay(root, 0);
    }
}
