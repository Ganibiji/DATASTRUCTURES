import java.util.*;

public class SerializeTree {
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

    static List<String> serialize(TreeNode node) {
        List<String> list = new ArrayList<>();
        helper(node, list);
        return list;
    }

    static void helper(TreeNode node, List<String> list) {
        if (node == null) {
            list.add("null");                      // keep the gaps
            return;
        }
        list.add(String.valueOf(node.val));
        helper(node.left, list);
        helper(node.right, list);
    }

    static TreeNode deserialize(List<String> data) {
        List<String> list = new ArrayList<>(data);
        Collections.reverse(list);                 // so we can remove from the end
        return rebuild(list);
    }

    static TreeNode rebuild(List<String> list) {
        String val = list.remove(list.size() - 1);
        if (val.charAt(0) == 'n') return null;
        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = rebuild(list);
        node.right = rebuild(list);
        return node;
    }

    public static void main(String[] args) {
        List<String> data = serialize(build(1, 2, 3, null, null, 4, 5));
        System.out.println(data);
        System.out.println(serialize(deserialize(data)).equals(data));
    }
}
