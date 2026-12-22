public class SegmentTreeDemo {
    static class Node {
        int data; final int start, end; Node left, right;
        Node(int s, int e) { start = s; end = e; }
    }

    static Node build(int[] arr, int start, int end) {
        Node node = new Node(start, end);
        if (start == end) { node.data = arr[start]; return node; }
        int mid = (start + end) / 2;
        node.left = build(arr, start, mid);
        node.right = build(arr, mid + 1, end);
        node.data = node.left.data + node.right.data;
        return node;
    }

    static int query(Node n, int qs, int qe) {
        if (n.start >= qs && n.end <= qe) return n.data;      // inside
        if (n.start > qe || n.end < qs) return 0;             // outside
        return query(n.left, qs, qe) + query(n.right, qs, qe);  // overlap
    }

    static int update(Node n, int index, int value) {
        if (index >= n.start && index <= n.end) {
            if (n.start == n.end) n.data = value;
            else n.data = update(n.left, index, value) + update(n.right, index, value);
        }
        return n.data;
    }

    static void display(Node n) {
        System.out.println("[" + n.start + "-" + n.end + "] " + n.data);
        if (n.left != null) display(n.left);
        if (n.right != null) display(n.right);
    }

    public static void main(String[] args) {
        int[] arr = {3, 8, 6, 7, -2, -8, 4, 9};        // the array typed in Main
        Node root = build(arr, 0, arr.length - 1);
        display(root);
        System.out.println("query(1,6) = " + query(root, 1, 6));
    }
}
