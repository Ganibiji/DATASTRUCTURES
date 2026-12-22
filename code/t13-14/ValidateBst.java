import java.util.*;

public class ValidateBst {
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

    static boolean valid(TreeNode n, Integer low, Integer high) {
        if (n == null) return true;
        if (low != null && n.val <= low) return false;
        if (high != null && n.val >= high) return false;
        return valid(n.left, low, n.val) && valid(n.right, n.val, high);
    }

    public static void main(String[] args) {
        System.out.println(valid(build(6, 4, 10, 2, 5, 8, 20, null, null, null, null, null, null, null, 31), null, null));
        System.out.println(valid(build(5, 1, 7, null, null, 4, 8), null, null));   // 4 is under 5's right side
    }
}
