public class AvlHeight {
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

    // the captured leftRotate: "+ 1" is inside max, and p is updated before c
    static Node capturedLeftRotate(Node c) {
        Node p = c.right, t = p.left;
        p.left = c;
        c.right = t;
        p.height = Math.max(height(p.left), height(p.right) + 1);
        c.height = Math.max(height(c.left), height(c.right) + 1);
        return p;
    }

    // ascending inserts only ever need left rotations
    static Node capturedInsert(int v, Node n) {
        if (n == null) return new Node(v);
        n.right = capturedInsert(v, n.right);
        fix(n);
        if (height(n.right) - height(n.left) > 1) return capturedLeftRotate(n);
        return n;
    }

    static int realHeight(Node n) { return n == null ? -1 : 1 + Math.max(realHeight(n.left), realHeight(n.right)); }

    public static void main(String[] args) {
        AvlHeight t = new AvlHeight();
        for (int i = 0; i < 1000; i++) t.insert(i);
        System.out.println("corrected:       stored=" + height(t.root) + " real=" + realHeight(t.root));

        Node one = new Node(0);                       // chain 0 -> 1 -> 2, then one rotation
        one.right = new Node(1); one.right.right = new Node(2);
        fix(one.right); fix(one);
        Node top = capturedLeftRotate(one);
        System.out.println("one captured rotation: stored=" + top.height + " real=" + realHeight(top));

        Node bad = null;
        for (int i = 0; i < 1000; i++) bad = capturedInsert(i, bad);
        System.out.println("captured rotate: stored=" + height(bad) + " real=" + realHeight(bad));
    }
}
