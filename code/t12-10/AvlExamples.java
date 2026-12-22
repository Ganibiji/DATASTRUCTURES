public class AvlExamples {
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

    static void run(int[] start, int extra) {
        AvlExamples t = new AvlExamples();
        for (int v : start) t.insert(v);
        t.insert(extra);
        StringBuilder s = new StringBuilder();
        level(t.root, s);
        System.out.println("insert " + extra + ": " + s);
    }

    static void level(Node root, StringBuilder s) {
        java.util.ArrayDeque<Node> q = new java.util.ArrayDeque<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node n = q.poll();
            s.append(n.value).append(' ');
            if (n.left != null) q.add(n.left);
            if (n.right != null) q.add(n.right);
        }
    }

    public static void main(String[] args) {
        run(new int[]{30, 5, 35, 32, 40}, 45);
        run(new int[]{13, 10, 15, 5, 11, 16, 4, 8}, 3);
        run(new int[]{13, 10, 15, 5, 11, 16, 4, 6}, 7);
        run(new int[]{5, 2, 7, 1, 4, 6, 9, 3, 16}, 15);
    }
}
