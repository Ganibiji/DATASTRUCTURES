import java.util.*;

public class AveragesAndSuccessor {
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

    static List<Double> averages(TreeNode root) {
        List<Double> result = new ArrayList<>();
        Queue<TreeNode> queue = new ArrayDeque<>();
        if (root != null) queue.add(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            double sum = 0;
            for (int i = 0; i < size; i++) {
                TreeNode n = queue.poll();
                sum += n.val;
                if (n.left != null) queue.add(n.left);
                if (n.right != null) queue.add(n.right);
            }
            result.add(sum / size);
        }
        return result;
    }

    static TreeNode successor(TreeNode root, int key) {
        Queue<TreeNode> queue = new ArrayDeque<>();
        if (root != null) queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode n = queue.poll();
            if (n.left != null) queue.add(n.left);
            if (n.right != null) queue.add(n.right);
            if (n.val == key) break;                       // == compares
        }
        return queue.peek();
    }

    public static void main(String[] args) {
        System.out.println(averages(build(3, 9, 20, null, null, 15, 7)));
        TreeNode t = build(3, 4, 8, 12, 14, 7, 11, null, null, 36, 9, null, null, 2, null,
                           null, null, null, null, null, 44);
        for (int key : new int[]{14, 11, 44}) {
            TreeNode s = successor(t, key);
            System.out.println("successor of " + key + " = " + (s == null ? "none" : s.val));
        }
    }
}
