import java.util.*;

public class BuildTree {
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

    static TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder.length == 0) return null;
        int r = preorder[0];                       // first in pre-order = root
        int index = 0;
        for (int i = 0; i < inorder.length; i++) {
            if (inorder[i] == r) index = i;        // splits left from right
        }
        TreeNode node = new TreeNode(r);
        node.left = buildTree(Arrays.copyOfRange(preorder, 1, index + 1),
                              Arrays.copyOfRange(inorder, 0, index));
        node.right = buildTree(Arrays.copyOfRange(preorder, index + 1, preorder.length),
                               Arrays.copyOfRange(inorder, index + 1, inorder.length));
        return node;
    }

    static void preOrder(TreeNode n, List<Integer> out) {
        if (n == null) return;
        out.add(n.val);
        preOrder(n.left, out);
        preOrder(n.right, out);
    }

    static void inOrder(TreeNode n, List<Integer> out) {
        if (n == null) return;
        inOrder(n.left, out);
        out.add(n.val);
        inOrder(n.right, out);
    }

    public static void main(String[] args) {
        TreeNode root = buildTree(new int[]{3, 9, 20, 15, 7}, new int[]{9, 3, 15, 20, 7});
        List<Integer> pre = new ArrayList<>(), in = new ArrayList<>();
        preOrder(root, pre);
        inOrder(root, in);
        System.out.println("pre-order: " + pre);
        System.out.println("in-order:  " + in);
    }
}
