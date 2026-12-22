import java.util.*;

public class Cousins {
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

    static TreeNode find(TreeNode n, int x) {
        if (n == null || n.val == x) return n;
        TreeNode l = find(n.left, x);
        return l != null ? l : find(n.right, x);
    }

    static int level(TreeNode n, TreeNode x, int lev) {
        if (n == null) return 0;
        if (n == x) return lev;
        int l = level(n.left, x, lev + 1);
        return l != 0 ? l : level(n.right, x, lev + 1);
    }

    static boolean siblings(TreeNode n, TreeNode x, TreeNode y) {
        if (n == null) return false;
        return (n.left == x && n.right == y) || (n.left == y && n.right == x)
                || siblings(n.left, x, y) || siblings(n.right, x, y);
    }

    static boolean cousins(TreeNode root, int x, int y) {
        TreeNode a = find(root, x), b = find(root, y);
        return level(root, a, 0) == level(root, b, 0) && !siblings(root, a, b);
    }

    public static void main(String[] args) {
        System.out.println(cousins(build(1, 2, 3, 4), 4, 3));
        System.out.println(cousins(build(1, 2, 3, null, 4, null, 5), 5, 4));
        System.out.println(cousins(build(1, 2, 3, null, 4), 2, 3));
    }
}
