// [NOTE] Count the ways to go from the top-left of an R x C grid to the bottom-right, moving only Right or Down.
public class MazeCount {

    // [NOTE] (r, c) = how many rows / columns are still left to cover, counting the cell you stand on.
    static int count(int r, int c) {
        if (r == 1 || c == 1) {   // [BASE] one row or one column left: only one straight way
            return 1;
        }
        int left = count(r - 1, c);   // [RECURSE] go down: one row less
        int right = count(r, c - 1);  // [RECURSE] go right: one column less
        return left + right;          // [WORK] total ways = ways via down + ways via right
    }

    public static void main(String[] args) {
        System.out.println(count(3, 3));
        System.out.println(count(2, 2));
        System.out.println(count(1, 5));   // [TIP] a single row has exactly one path
        System.out.println(count(3, 7));
    }
}
