public class SudokuSolver {
    static boolean courseRowCheck = false;

    static boolean solve(int[][] board) {
        int row = -1, col = -1;
        for (int i = 0; i < 9 && row == -1; i++)
            for (int j = 0; j < 9; j++)
                if (board[i][j] == 0) { row = i; col = j; break; }
        if (row == -1) return true;                  // nothing left to fill

        for (int number = 1; number <= 9; number++) {
            if (isSafe(board, row, col, number)) {
                board[row][col] = number;
                if (solve(board)) return true;
                board[row][col] = 0;                 // backtrack
            }
        }
        return false;
    }

    static boolean isSafe(int[][] board, int row, int col, int num) {
        for (int i = 0; i < 9; i++)                  // row
            if (board[row][courseRowCheck ? col : i] == num) return false;
        for (int[] r : board)                        // column
            if (r[col] == num) return false;
        int rowStart = row - row % 3, colStart = col - col % 3;
        for (int r = rowStart; r < rowStart + 3; r++)
            for (int c = colStart; c < colStart + 3; c++)
                if (board[r][c] == num) return false;
        return true;
    }

    static int badRows(int[][] board) {
        int bad = 0;
        for (int[] r : board) {
            if (java.util.Arrays.stream(r).distinct().count() < 9) bad++;
        }
        return bad;
    }

    static int[][] puzzle() {
        String[] p = {"306508400", "520000000", "087000031", "003010080", "900863005",
                      "050090600", "130000250", "000000074", "005206300"};
        int[][] b = new int[9][9];
        for (int i = 0; i < 9; i++)
            for (int j = 0; j < 9; j++) b[i][j] = p[i].charAt(j) - '0';
        return b;
    }

    public static void main(String[] args) {
        int[][] board = puzzle();
        if (solve(board)) {
            for (int[] r : board) {
                for (int n : r) System.out.print(n + " ");
                System.out.println();
            }
        } else System.out.println("Cannot solve");
        System.out.println("rows with repeats (correct check): " + badRows(board));

        courseRowCheck = true;
        int[][] again = puzzle();
        boolean ok = solve(again);
        System.out.println("course row check says solved=" + ok
            + ", rows with repeats: " + (ok ? badRows(again) : 0));
    }
}
