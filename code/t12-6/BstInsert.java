public class BstInsert {
    static class Node { int value, height; Node left, right; Node(int v) { value = v; } }
    Node root;

    int height(Node n) { return n == null ? -1 : n.height; }

    void insert(int value) { root = insert(value, root); }

    private Node insert(int value, Node node) {
        if (node == null) return new Node(value);
        if (value < node.value) node.left = insert(value, node.left);
        if (value > node.value) node.right = insert(value, node.right);
        node.height = Math.max(height(node.left), height(node.right)) + 1;
        return node;
    }

    boolean balanced(Node n) {
        if (n == null) return true;
        return Math.abs(height(n.left) - height(n.right)) <= 1 && balanced(n.left) && balanced(n.right);
    }

    void display(Node n, String details) {
        if (n == null) return;
        System.out.println(details + n.value);
        display(n.left, "Left child of " + n.value + " : ");      // exactly once
        display(n.right, "Right child of " + n.value + " : ");
    }

    public static void main(String[] args) {
        BstInsert tree = new BstInsert();
        for (int v : new int[]{5, 2, 7, 1, 4, 6, 9, 8, 3, 10}) tree.insert(v);
        tree.display(tree.root, "Root Node: ");
        System.out.println("balanced = " + tree.balanced(tree.root));
    }
}
