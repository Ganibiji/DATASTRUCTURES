import java.util.*;

public class DfsStack {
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

    static List<Integer> dfsStack(TreeNode node) {
        List<Integer> order = new ArrayList<>();
        if (node == null) return order;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(node);
        while (!stack.isEmpty()) {
            TreeNode removed = stack.pop();
            order.add(removed.val);
            if (removed.right != null) stack.push(removed.right);  // pushed first,
            if (removed.left != null) stack.push(removed.left);    // so left is visited first
        }
        return order;
    }

    public static void main(String[] args) {
        System.out.println(dfsStack(build(12, 3, 9, 5, 6, 18, null, null, null, 4)));
    }
}
