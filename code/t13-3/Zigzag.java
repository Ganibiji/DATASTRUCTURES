import java.util.*;

public class Zigzag {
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

    static List<List<Integer>> zigzag(TreeNode root, boolean flipEveryNode) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        boolean reverse = false;
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                if (!reverse) {
                    TreeNode n = queue.pollFirst();
                    level.add(n.val);
                    if (n.left != null) queue.addLast(n.left);
                    if (n.right != null) queue.addLast(n.right);
                } else {
                    TreeNode n = queue.pollLast();
                    level.add(n.val);
                    if (n.right != null) queue.addFirst(n.right);
                    if (n.left != null) queue.addFirst(n.left);
                }
                if (flipEveryNode) reverse = !reverse;     // wrong place
            }
            if (!flipEveryNode) reverse = !reverse;        // once per level
            result.add(level);
        }
        return result;
    }

    public static void main(String[] args) {
        TreeNode t = build(1, 2, 3, 4, 5, 6, 7);
        System.out.println("per level: " + zigzag(t, false));
        System.out.println("per node:  " + zigzag(t, true));
    }
}
