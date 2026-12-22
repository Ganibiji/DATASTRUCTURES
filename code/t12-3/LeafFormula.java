public class LeafFormula {
    static class Node { Node left, right; Node(Node l, Node r) { left = l; right = r; } }
    static int leaves, two;

    static void count(Node n) {
        if (n == null) return;
        if (n.left == null && n.right == null) leaves++;
        if (n.left != null && n.right != null) two++;
        count(n.left);
        count(n.right);
    }

    public static void main(String[] args) {
        Node x = new Node(null, null);
        count(new Node(x, x));                       // a root with two leaves
        System.out.println("leaves=" + leaves + " two-child nodes (root included)=" + two);
        System.out.println("formula without the root would give " + (1 + two - 1));

        for (int h = 0; h <= 3; h++)
            System.out.println("perfect tree h=" + h + ": nodes=" + ((1 << (h + 1)) - 1)
                    + " leaves=" + (1 << h) + " internal=" + ((1 << h) - 1));
    }
}
