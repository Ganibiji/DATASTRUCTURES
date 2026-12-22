public class TreeTypes {
    static class Node { Node left, right; Node(Node l, Node r) { left = l; right = r; } }

    static int size(Node n)   { return n == null ? 0 : 1 + size(n.left) + size(n.right); }
    static int height(Node n) { return n == null ? -1 : 1 + Math.max(height(n.left), height(n.right)); }

    static boolean full(Node n) {                       // every node has 0 or 2 children
        if (n == null) return true;
        if ((n.left == null) != (n.right == null)) return false;
        return full(n.left) && full(n.right);
    }
    static boolean perfect(Node n) { return size(n) == (1 << (height(n) + 1)) - 1; }
    static boolean complete(Node n, int index, int size) {   // array positions have no gaps
        if (n == null) return true;
        if (index >= size) return false;
        return complete(n.left, 2 * index + 1, size) && complete(n.right, 2 * index + 2, size);
    }
    static void report(String name, Node n) {
        System.out.println(name + ": full=" + full(n) + " complete=" + complete(n, 0, size(n)) + " perfect=" + perfect(n));
    }

    public static void main(String[] args) {
        Node x = new Node(null, null);
        report("three nodes   ", new Node(x, x));
        report("left child only", new Node(x, null));
        report("skewed chain  ", new Node(null, new Node(null, x)));
    }
}
