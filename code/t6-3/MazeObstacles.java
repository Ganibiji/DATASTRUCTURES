// [NOTE] Maze with obstacles: a boolean matrix, true = open cell, false = river (blocked). Moves: Down and Right only.
public class MazeObstacles {

    static void pathRestrictions(String p, boolean[][] maze, int r, int c) {
        if (r == maze.length - 1 && c == maze[0].length - 1) {   // [BASE] bottom-right cell reached: print the path
            System.out.println(p);
            return;
        }
        if (!maze[r][c]) {   // [BASE] landed on a river: this call just returns
            return;
        }
        if (r < maze.length - 1) {
            pathRestrictions(p + 'D', maze, r + 1, c);   // [RECURSE] down
        }
        if (c < maze[0].length - 1) {
            pathRestrictions(p + 'R', maze, r, c + 1);   // [RECURSE] right
        }
    }

    public static void main(String[] args) {
        boolean[][] board = {
            {true, true, true},
            {true, false, true},
            {true, true, true}
        };
        pathRestrictions("", board, 0, 0);
        System.out.println("--- no obstacle ---");
        boolean[][] open = {
            {true, true, true},
            {true, true, true},
            {true, true, true}
        };
        pathRestrictions("", open, 0, 0);
    }
}
