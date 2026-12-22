import java.util.*;

public class KthSmallest {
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

    static int count;

    static TreeNode find(TreeNode n, int k) {              // in-order visits values in sorted order
        if (n == null) return null;
        TreeNode left = find(n.left, k);
        if (left != null) return left;
        if (++count == k) return n;
        return find(n.right, k);
    }

    static int kthSmallest(TreeNode root, int k) {
        count = 0;                                          // reset for every call
        return find(root, k).val;                           // assumes 1 <= k <= size
    }

    public static void main(String[] args) {
        TreeNode t = build(5, 3, 6, 2, 4, null, null, 1);
        System.out.println(kthSmallest(t, 3));
        System.out.println(kthSmallest(build(3, 1, 4, null, 2), 1));
    }
}
