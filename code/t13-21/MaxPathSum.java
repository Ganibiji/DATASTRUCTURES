import java.util.*;

public class MaxPathSum {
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

    static int ans;

    static int maxPathSum(TreeNode root) {
        ans = Integer.MIN_VALUE;
        helper(root);
        return ans;
    }

    static int helper(TreeNode node) {
        if (node == null) return 0;
        int left = Math.max(0, helper(node.left));     // drop negative branches
        int right = Math.max(0, helper(node.right));
        ans = Math.max(ans, left + right + node.val);  // path bending here
        return Math.max(left, right) + node.val;       // parent can use one side
    }

    public static void main(String[] args) {
        System.out.println(maxPathSum(build(1, 2, 3)));
        System.out.println(maxPathSum(build(-10, 9, 20, null, null, 15, 7)));
        System.out.println(maxPathSum(build(-3)));
    }
}
