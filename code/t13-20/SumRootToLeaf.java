import java.util.*;

public class SumRootToLeaf {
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

    static int sumNumbers(TreeNode root) {
        return helper(root, 0);
    }

    static int helper(TreeNode node, int sum) {
        if (node == null) return 0;
        sum = sum * 10 + node.val;                 // append this digit
        if (node.left == null && node.right == null) return sum;
        return helper(node.left, sum) + helper(node.right, sum);
    }

    public static void main(String[] args) {
        System.out.println(sumNumbers(build(1, 2, 3)));
        System.out.println(sumNumbers(build(4, 9, 0, 5, 1)));
    }
}
