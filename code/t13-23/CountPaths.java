import java.util.*;

public class CountPaths {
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

    static int countPaths(TreeNode node, int sum) {
        return helper(node, sum, new ArrayList<>());
    }

    static int helper(TreeNode node, int sum, List<Integer> path) {
        if (node == null) return 0;
        path.add(node.val);
        int count = 0;
        int s = 0;
        // every path that ends at this node
        ListIterator<Integer> itr = path.listIterator(path.size());
        while (itr.hasPrevious()) {
            s += itr.previous();
            if (s == sum) count++;
        }
        count += helper(node.left, sum, path) + helper(node.right, sum, path);
        path.remove(path.size() - 1);              // backtrack
        return count;
    }

    // as written in the screenshot: the left call receives s instead of sum
    static int asCaptured(TreeNode node, int sum, List<Integer> path) {
        if (node == null) return 0;
        path.add(node.val);
        int count = 0;
        int s = 0;
        ListIterator<Integer> itr = path.listIterator(path.size());
        while (itr.hasPrevious()) {
            s += itr.previous();
            if (s == sum) count++;
        }
        count += asCaptured(node.left, s, path) + asCaptured(node.right, sum, path);
        path.remove(path.size() - 1);
        return count;
    }

    public static void main(String[] args) {
        TreeNode root = build(1, 3, 2, null, null, 1, 3, 11, null, 2, null,
                              null, null, null, 2, 16);
        System.out.println("fixed:       " + countPaths(root, 3));
        System.out.println("as captured: " + asCaptured(root, 3, new ArrayList<>()));
    }
}
