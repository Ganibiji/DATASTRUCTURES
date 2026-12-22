public class Traversals {
    static class Node {
        int value; Node left, right;
        Node(int v, Node l, Node r) { value = v; left = l; right = r; }
    }
    static StringBuilder out = new StringBuilder();

    static void pre(Node n)  { if (n == null) return; out.append(n.value + " "); pre(n.left); pre(n.right); }
    static void in(Node n)   { if (n == null) return; in(n.left); out.append(n.value + " "); in(n.right); }
    static void post(Node n) { if (n == null) return; post(n.left); post(n.right); out.append(n.value + " "); }

    // what the captured postOrder does: it recurses with preOrder
    static void capturedPost(Node n) { if (n == null) return; pre(n.left); pre(n.right); out.append(n.value + " "); }

    static void show(String name) { System.out.println(name + out); out.setLength(0); }

    public static void main(String[] args) {
        Node root = new Node(10,
                new Node(20, new Node(15, null, null), new Node(13, null, null)),
                new Node(12, null, null));
        pre(root);          show("pre-order:     ");
        in(root);           show("in-order:      ");
        post(root);         show("post-order:    ");
        capturedPost(root); show("captured post: ");
    }
}
