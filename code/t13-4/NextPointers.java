import java.util.*;

public class NextPointers {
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

    static TreeNode connect(TreeNode root) {              // perfect tree only
        if (root == null) return null;
        TreeNode leftMost = root;
        while (leftMost.left != null) {
            TreeNode current = leftMost;
            while (current != null) {
                current.left.next = current.right;
                if (current.next != null) current.right.next = current.next.left;
                current = current.next;
            }
            leftMost = leftMost.left;
        }
        return root;
    }

    public static void main(String[] args) {
        for (TreeNode start = connect(build(1, 2, 3, 4, 5, 6, 7)); start != null; start = start.left) {
            for (TreeNode n = start; n != null; n = n.next) System.out.print(n.val + " -> ");
            System.out.println("null");
        }
    }
}
