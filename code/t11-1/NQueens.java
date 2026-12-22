public class NQueens {
    static int queens(boolean[][] board, int row, boolean show) {
        if (row == board.length) {
            if (show) display(board);
            return 1;
        }
        int count = 0;
        for (int col = 0; col < board.length; col++) {
            if (isSafe(board, row, col)) {
                board[row][col] = true;
                count += queens(board, row + 1, show);
                board[row][col] = false;              // backtrack
            }
        }
        return count;
    }

    static boolean isSafe(boolean[][] board, int row, int col) {
        for (int i = 0; i < row; i++)
            if (board[i][col]) return false;
        for (int i = 1; i <= Math.min(row, col); i++)
            if (board[row - i][col - i]) return false;
        for (int i = 1; i <= Math.min(row, board.length - col - 1); i++)
            if (board[row - i][col + i]) return false;
        return true;
    }

    static void display(boolean[][] board) {
        for (boolean[] row : board) {
            for (boolean q : row) System.out.print(q ? "Q " : "X ");
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("N=4 solutions: " + queens(new boolean[4][4], 0, true));
        System.out.println("N=5 solutions: " + queens(new boolean[5][5], 0, false));
        System.out.println("N=8 solutions: " + queens(new boolean[8][8], 0, false));
    }
}
