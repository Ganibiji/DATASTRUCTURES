import java.util.*;

public class Diameter {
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

    static int best;                                       // longest path, counted in edges

    static int height(TreeNode n) {                        // counted in nodes
        if (n == null) return 0;
        int l = height(n.left), r = height(n.right);
        best = Math.max(best, l + r);
        return Math.max(l, r) + 1;
    }

    static int diameter(TreeNode root) {
        best = 0;                                          // reset for every call
        height(root);
        return best;
    }

    public static void main(String[] args) {
        System.out.println(diameter(build(1, 2, 3, 4, 5)));
        System.out.println(diameter(build(1, 2, 3, 4, 5, 8, 9)));
        System.out.println(diameter(build(1)));
    }
}
