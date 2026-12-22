// [NOTE] All paths in a maze when you may move Down, Right, Up and Left. Needs BACKTRACKING so the recursion never loops.
public class AllPaths {

    static void allPath(String p, boolean[][] maze, int r, int c) {
        if (r == maze.length - 1 && c == maze[0].length - 1) {   // [BASE] destination reached: print this path
            System.out.println(p);
            return;
        }
        if (!maze[r][c]) {   // [BASE] already on the current path (or a river): stop
            return;
        }
        // [WORK] I am considering this block in my path, so no deeper call may step on it again
        maze[r][c] = false;

        if (r < maze.length - 1) {
            allPath(p + 'D', maze, r + 1, c);   // [RECURSE] down
        }
        if (c < maze[0].length - 1) {
            allPath(p + 'R', maze, r, c + 1);   // [RECURSE] right
        }
        if (r > 0) {
            allPath(p + 'U', maze, r - 1, c);   // [RECURSE] up
        }
        if (c > 0) {
            allPath(p + 'L', maze, r, c - 1);   // [RECURSE] left
        }

        // [TIP] BACKTRACK: this call is about to return, so undo what it changed. Forget this and later paths are blocked.
        maze[r][c] = true;
    }

    public static void main(String[] args) {
        boolean[][] board = {
            {true, true, true},
            {true, true, true},
            {true, true, true}
        };
        allPath("", board, 0, 0);
    }
}
