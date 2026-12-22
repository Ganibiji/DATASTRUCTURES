import java.util.Arrays;

// [NOTE] Same as AllPaths, but also print the maze with the step number of every cell on the path.
public class AllPathsPrint {

    static void allPathPrint(String p, boolean[][] maze, int r, int c, int[][] path, int step) {
        if (r == maze.length - 1 && c == maze[0].length - 1) {   // [BASE] destination: record the last step, then print
            path[r][c] = step;
            for (int[] arr : path) {
                System.out.println(Arrays.toString(arr));
            }
            System.out.println(p);
            System.out.println();
            return;
        }
        if (!maze[r][c]) {   // [BASE] visited already or blocked
            return;
        }
        maze[r][c] = false;   // [WORK] this cell is on my path now
        path[r][c] = step;    // [WORK] remember the step number in this cell

        if (r < maze.length - 1) {
            allPathPrint(p + 'D', maze, r + 1, c, path, step + 1);   // [RECURSE] down
        }
        if (c < maze[0].length - 1) {
            allPathPrint(p + 'R', maze, r, c + 1, path, step + 1);   // [RECURSE] right
        }
        if (r > 0) {
            allPathPrint(p + 'U', maze, r - 1, c, path, step + 1);   // [RECURSE] up
        }
        if (c > 0) {
            allPathPrint(p + 'L', maze, r, c - 1, path, step + 1);   // [RECURSE] left
        }

        // [TIP] BACKTRACK: free the cell and wipe its step number before returning to the caller
        maze[r][c] = true;
        path[r][c] = 0;
    }

    public static void main(String[] args) {
        boolean[][] board = {
            {true, true, true},
            {true, true, true},
            {true, true, true}
        };
        int[][] path = new int[board.length][board[0].length];
        allPathPrint("", board, 0, 0, path, 1);
    }
}
