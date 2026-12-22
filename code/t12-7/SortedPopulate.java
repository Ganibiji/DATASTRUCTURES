public class SortedPopulate {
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

    void populateSorted(int[] nums, int start, int end) {    // end is exclusive
        if (start >= end) return;
        int mid = (start + end) / 2;
        insert(nums[mid]);
        populateSorted(nums, start, mid);
        populateSorted(nums, mid + 1, end);
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        SortedPopulate plain = new SortedPopulate();
        for (int v : nums) plain.insert(v);
        System.out.println("one by one:     height=" + plain.root.height + " root=" + plain.root.value);

        SortedPopulate mid = new SortedPopulate();
        mid.populateSorted(nums, 0, nums.length);
        System.out.println("middle first:   height=" + mid.root.height + " root=" + mid.root.value
                + " balanced=" + mid.balanced(mid.root));
    }
}
