import java.util.*;

public class LevelOnePractice {
    static class TreeNode {
        int val; TreeNode left, right, next;
        TreeNode(int val) { this.val = val; }
    }

    // builds a tree from LeetCode's level-order form, null = missing child
    static TreeNode build(Integer... v) {
        if (v.length == 0 || v[0] == null) return null;
        TreeNode root = new TreeNode(v[0]);
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        for (int i = 1; i < v.length; ) {
            TreeNode n = q.poll();
            if (v[i] != null) q.add(n.left = new TreeNode(v[i]));
            i++;
            if (i < v.length && v[i] != null) q.add(n.right = new TreeNode(v[i]));
            i++;
        }
        return root;
    }

    static boolean identical(TreeNode a, TreeNode b) {
        if (a == null || b == null) return a == b;
        return a.val == b.val && identical(a.left, b.left) && identical(a.right, b.right);
    }

    // height in nodes, or -1 as soon as a subtree is unbalanced
    static int balancedHeight(TreeNode n) {
        if (n == null) return 0;
        int l = balancedHeight(n.left), r = balancedHeight(n.right);
        if (l < 0 || r < 0 || Math.abs(l - r) > 1) return -1;
        return Math.max(l, r) + 1;
    }

    static boolean childrenSum(TreeNode n) {
        if (n == null || (n.left == null && n.right == null)) return true;
        int sum = (n.left == null ? 0 : n.left.val) + (n.right == null ? 0 : n.right.val);
        return n.val == sum && childrenSum(n.left) && childrenSum(n.right);
    }

    static int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }

    static int maxSiblingGcd(TreeNode n) {
        if (n == null) return 0;
        int here = n.left != null && n.right != null ? gcd(n.left.val, n.right.val) : 0;
        return Math.max(here, Math.max(maxSiblingGcd(n.left), maxSiblingGcd(n.right)));
    }

    // reverse in-order visits a BST from largest to smallest
    static int kthLargest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode n = root;
        while (n != null || !stack.isEmpty()) {
            while (n != null) { stack.push(n); n = n.right; }
            n = stack.pop();
            if (--k == 0) return n.val;
            n = n.left;
        }
        throw new IllegalArgumentException("k is larger than the tree");
    }

    static Integer successor(TreeNode root, int key) {
        Integer best = null;
        while (root != null) {
            if (root.val > key) { best = root.val; root = root.left; }
            else root = root.right;
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(identical(build(1, 2, 3), build(1, 2, 3)));
        System.out.println(balancedHeight(build(1, 2, null, 3)) >= 0);
        System.out.println(childrenSum(build(10, 4, 6, 1, 3)));
        System.out.println(maxSiblingGcd(build(1, 12, 18, 5, 10)));
        TreeNode bst = build(5, 3, 7, 2, 4, 6, 8);
        System.out.println(kthLargest(bst, 3));
        System.out.println(successor(bst, 4));
    }
}
