import java.util.*;

public class PathArray {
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

    static boolean findPath(TreeNode node, int[] arr) {
        if (node == null) return arr.length == 0;
        return helper(node, arr, 0);
    }

    static boolean helper(TreeNode node, int[] arr, int index) {
        if (node == null) return false;
        if (index >= arr.length || node.val != arr[index]) return false;
        if (node.left == null && node.right == null && index == arr.length - 1) return true;
        return helper(node.left, arr, index + 1) || helper(node.right, arr, index + 1);
    }

    public static void main(String[] args) {
        TreeNode root = build(3, 5, 9, null, null, 10, 12, 16, null, 8);
        System.out.println(findPath(root, new int[]{3, 9, 12, 8}));
        System.out.println(findPath(root, new int[]{3, 9, 12}));   // 12 is not a leaf
    }
}
