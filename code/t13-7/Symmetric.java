import java.util.*;

public class Symmetric {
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

    static boolean isSymmetric(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();         // LinkedList accepts null
        queue.add(root.left);
        queue.add(root.right);
        while (!queue.isEmpty()) {
            TreeNode left = queue.poll(), right = queue.poll();
            if (left == null && right == null) continue;
            if (left == null || right == null) return false;
            if (left.val != right.val) return false;
            queue.add(left.left);
            queue.add(right.right);                         // outer pair
            queue.add(left.right);
            queue.add(right.left);                          // inner pair
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isSymmetric(build(1, 2, 2, 3, 4, 4, 3)));
        System.out.println(isSymmetric(build(1, 2, 2, null, 3, null, 3)));
    }
}
