import java.util.ArrayList;

// [NOTE] Print the paths, return them in a list, and allow diagonal moves. D = down, R = right.
public class MazePaths {

    // [NOTE] p = path walked so far (processed), r and c = rows and columns still left (unprocessed).
    static void path(String p, int r, int c) {
        if (r == 1 && c == 1) {   // [BASE] reached the destination: print the path
            System.out.println(p);
            return;
        }
        if (r > 1) {
            path(p + 'D', r - 1, c);   // [RECURSE] move down
        }
        if (c > 1) {
            path(p + 'R', r, c - 1);   // [RECURSE] move right
        }
    }

    static ArrayList<String> pathRet(String p, int r, int c) {
        if (r == 1 && c == 1) {   // [BASE] destination: a list holding the one finished path
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();   // [NOTE] every call builds its own list
        if (r > 1) {
            list.addAll(pathRet(p + 'D', r - 1, c));   // [RECURSE] collect the paths that go down
        }
        if (c > 1) {
            list.addAll(pathRet(p + 'R', r, c - 1));   // [RECURSE] collect the paths that go right
        }
        return list;
    }

    // [NOTE] V = vertical, H = horizontal, D = diagonal (one step down AND one step right).
    static ArrayList<String> pathRetDiagonal(String p, int r, int c) {
        if (r == 1 && c == 1) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        if (r > 1 && c > 1) {   // [TIP] the diagonal needs both a row and a column left
            list.addAll(pathRetDiagonal(p + 'D', r - 1, c - 1));
        }
        if (r > 1) {
            list.addAll(pathRetDiagonal(p + 'V', r - 1, c));
        }
        if (c > 1) {
            list.addAll(pathRetDiagonal(p + 'H', r, c - 1));
        }
        return list;
    }

    public static void main(String[] args) {
        path("", 3, 3);
        System.out.println(pathRet("", 3, 3));
        System.out.println(pathRetDiagonal("", 3, 3));
        System.out.println(pathRetDiagonal("", 3, 3).size() + " paths with diagonals");
    }
}
