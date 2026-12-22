const write = text => process.stdout.write(String(text));

function isSafe(board, row, col) {
  const n = board.length;
  for (let i = 0; i < row; i++) if (board[i][col]) return false;
  for (let i = 1; i <= Math.min(row, col); i++) if (board[row - i][col - i]) return false;
  for (let i = 1; i <= Math.min(row, n - col - 1); i++) if (board[row - i][col + i]) return false;
  return true;
}

function display(board) {
  for (const row of board) {
    for (const q of row) write(q ? "Q " : "X ");
    console.log();
  }
  console.log();
}

function queens(board, row, show) {
  if (row === board.length) {
    if (show) display(board);
    return 1;
  }
  let count = 0;
  for (let col = 0; col < board.length; col++) {
    if (isSafe(board, row, col)) {
      board[row][col] = true;
      count += queens(board, row + 1, show);
      board[row][col] = false;
    }
  }
  return count;
}

const emptyBoard = n => Array.from({ length: n }, () => Array(n).fill(false));
console.log("N=4 solutions: " + queens(emptyBoard(4), 0, true));
console.log("N=5 solutions: " + queens(emptyBoard(5), 0, false));
console.log("N=8 solutions: " + queens(emptyBoard(8), 0, false));
