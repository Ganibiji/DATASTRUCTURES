public class AvlRotations {
    static class Node { int value, height; Node left, right; Node(int v) { value = v; } }
    Node root;

    static int height(Node n) { return n == null ? -1 : n.height; }
    static void fix(Node n)   { n.height = Math.max(height(n.left), height(n.right)) + 1; }

    static Node rightRotate(Node p) {
        Node c = p.left, t = c.right;
        c.right = p;
        p.left = t;
        fix(p);                      // lower node first
        fix(c);
        return c;
    }

    static Node leftRotate(Node c) {
        Node p = c.right, t = p.left;
        p.left = c;
        c.right = t;
        fix(c);                      // lower node first
        fix(p);
        return p;
    }

    static Node rotate(Node n) {
        if (height(n.left) - height(n.right) > 1) {
            if (height(n.left.left) < height(n.left.right)) n.left = leftRotate(n.left);     // left-right
            return rightRotate(n);                                                           // left-left
        }
        if (height(n.right) - height(n.left) > 1) {
            if (height(n.right.right) < height(n.right.left)) n.right = rightRotate(n.right); // right-left
            return leftRotate(n);                                                            // right-right
        }
        return n;
    }

    void insert(int v) { root = insert(v, root); }

    private Node insert(int v, Node n) {
        if (n == null) return new Node(v);
        if (v < n.value) n.left = insert(v, n.left);
        if (v > n.value) n.right = insert(v, n.right);
        fix(n);
        return rotate(n);
    }

    static void inOrder(Node n, StringBuilder s) {
        if (n == null) return;
        inOrder(n.left, s); s.append(n.value).append(' '); inOrder(n.right, s);
    }

    public static void main(String[] args) {
        int[][] cases = {{30, 20, 10}, {30, 10, 20}, {10, 20, 30}, {10, 30, 20}};
        String[] names = {"left-left  ", "left-right ", "right-right", "right-left "};
        for (int i = 0; i < cases.length; i++) {
            AvlRotations t = new AvlRotations();
            for (int v : cases[i]) t.insert(v);
            System.out.println(names[i] + " -> root=" + t.root.value + " left=" + t.root.left.value
                    + " right=" + t.root.right.value);
        }
    }
}
