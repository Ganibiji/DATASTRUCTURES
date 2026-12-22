import java.util.*;

public class SortedArrayToBst {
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

    static TreeNode build(int[] a, int lo, int hi) {          // hi is inclusive
        if (lo > hi) return null;
        int mid = lo + (hi - lo) / 2;
        TreeNode node = new TreeNode(a[mid]);
        node.left = build(a, lo, mid - 1);
        node.right = build(a, mid + 1, hi);
        return node;
    }

    static void print(TreeNode n, String indent) {
        if (n == null) return;
        System.out.println(indent + n.val);
        print(n.left, indent + "    ");
        print(n.right, indent + "    ");
    }

    public static void main(String[] args) {
        int[] nums = {-10, -3, 0, 5, 9};
        print(build(nums, 0, nums.length - 1), "");
    }
}
