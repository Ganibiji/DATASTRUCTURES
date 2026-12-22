public class ArrayTree {
    public static void main(String[] args) {
        Integer[] tree = {5, 6, 8, 9, null, 11};     // index 0 is the root
        for (int i = 0; i < tree.length; i++) {
            if (tree[i] == null) continue;
            int l = 2 * i + 1, r = 2 * i + 2;
            System.out.println("index " + i + " value " + tree[i]
                    + "  left=" + (l < tree.length ? tree[l] : null)
                    + "  right=" + (r < tree.length ? tree[r] : null));
        }
    }
}
