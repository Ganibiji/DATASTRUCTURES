let courseRowCheck = false; // true reproduces the bug in the course's row check

function isSafe(board, row, col, num) {
  for (let i = 0; i < 9; i++) if (board[row][courseRowCheck ? col : i] === num) return false;
  for (const r of board) if (r[col] === num) return false;
  const rowStart = row - (row % 3), colStart = col - (col % 3);
  for (let r = rowStart; r < rowStart + 3; r++) {
    for (let c = colStart; c < colStart + 3; c++) {
      if (board[r][c] === num) return false;
    }
  }
  return true;
}

function solve(board) {
  const row = board.findIndex(r => r.includes(0));
  if (row === -1) return true;
  const col = board[row].indexOf(0);
  for (let number = 1; number <= 9; number++) {
    if (isSafe(board, row, col, number)) {
      board[row][col] = number;
      if (solve(board)) return true;
      board[row][col] = 0;
    }
  }
  return false;
}

const badRows = board => board.filter(r => new Set(r).size < 9).length;

const puzzle = () => ["306508400", "520000000", "087000031", "003010080", "900863005",
  "050090600", "130000250", "000000074", "005206300"].map(row => [...row].map(Number));

const board = puzzle();
if (solve(board)) {
  for (const r of board) console.log(r.join(" ") + " ");
} else {
  console.log("Cannot solve");
}
console.log("rows with repeats (correct check): " + badRows(board));
courseRowCheck = true;
const again = puzzle();
const ok = solve(again);
console.log(`course row check says solved=${ok}, rows with repeats: ${ok ? badRows(again) : 0}`);
