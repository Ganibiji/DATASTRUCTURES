import java.util.*;

public class LowestCommonAncestor {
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

    static TreeNode lca(TreeNode root, int p, int q) {
        if (root == null || root.val == p || root.val == q) return root;
        TreeNode left = lca(root.left, p, q);
        TreeNode right = lca(root.right, p, q);
        if (left != null && right != null) return root;       // one on each side
        return left != null ? left : right;
    }

    public static void main(String[] args) {
        TreeNode t = build(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        System.out.println(lca(t, 5, 1).val);
        System.out.println(lca(t, 5, 4).val);
        System.out.println(lca(t, 7, 8).val);
    }
}
