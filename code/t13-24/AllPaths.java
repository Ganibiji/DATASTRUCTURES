import java.util.*;

public class AllPaths {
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

    static List<List<Integer>> findPaths(TreeNode node, int sum) {
        List<List<Integer>> paths = new ArrayList<>();
        helper(node, sum, new ArrayList<>(), paths);
        return paths;
    }

    static void helper(TreeNode node, int sum, List<Integer> path, List<List<Integer>> paths) {
        if (node == null) return;
        path.add(node.val);
        if (node.val == sum && node.left == null && node.right == null) {
            paths.add(new ArrayList<>(path));      // store a copy
        } else {
            helper(node.left, sum - node.val, path, paths);
            helper(node.right, sum - node.val, path, paths);
        }
        path.remove(path.size() - 1);              // backtrack
    }

    public static void main(String[] args) {
        TreeNode root = build(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1);
        System.out.println(findPaths(root, 22));
    }
}
