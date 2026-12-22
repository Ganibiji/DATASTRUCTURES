public class NKnights {
    static int count = 0;
    static final int[][] ATTACKERS = {{-2, -1}, {-1, -2}, {-2, 1}, {-1, 2}};

    static void knight(boolean[][] board, int row, int col, int knights) {
        if (knights == 0) {
            if (++count == 1) display(board);        // print only the first answer
            return;
        }
        if (row == board.length - 1 && col == board.length) return;
        if (col == board.length) {
            knight(board, row + 1, 0, knights);
            return;
        }
        if (isSafe(board, row, col)) {
            board[row][col] = true;
            knight(board, row, col + 1, knights - 1);
            board[row][col] = false;
        }
        knight(board, row, col + 1, knights);        // leave this square empty
    }

    static boolean isSafe(boolean[][] board, int row, int col) {
        for (int[] d : ATTACKERS) {                  // only squares above can hold a knight
            int r = row + d[0], c = col + d[1];
            if (r >= 0 && c >= 0 && c < board.length && board[r][c]) return false;
        }
        return true;
    }

    static void display(boolean[][] board) {
        for (boolean[] row : board) {
            for (boolean k : row) System.out.print(k ? "K " : "X ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        knight(new boolean[4][4], 0, 0, 4);
        System.out.println("ways to place 4 knights on 4x4: " + count);
    }
}
