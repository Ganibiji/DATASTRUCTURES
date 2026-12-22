public class TreeTerms {
    static class Node {
        int value; Node left, right;
        Node(int value, Node left, Node right) { this.value = value; this.left = left; this.right = right; }
    }

    static int size(Node n)   { return n == null ? 0 : 1 + size(n.left) + size(n.right); }
    static int height(Node n) { return n == null ? -1 : 1 + Math.max(height(n.left), height(n.right)); }
    static int leaves(Node n) {
        if (n == null) return 0;
        if (n.left == null && n.right == null) return 1;
        return leaves(n.left) + leaves(n.right);
    }
    static Node leaf(int v) { return new Node(v, null, null); }

    public static void main(String[] args) {
        // the tree drawn in the lecture
        Node nine = new Node(9, leaf(3), leaf(4));
        Node root = new Node(5, new Node(6, leaf(14), null), new Node(8, nine, leaf(11)));
        System.out.println("size   = " + size(root));
        System.out.println("height = " + height(root));
        System.out.println("leaves = " + leaves(root));
    }
}
