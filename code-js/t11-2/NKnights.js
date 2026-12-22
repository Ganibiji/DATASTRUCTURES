const write = text => process.stdout.write(String(text));

const ATTACKERS = [[-2, -1], [-1, -2], [-2, 1], [-1, 2]];
let count = 0;

function isSafe(board, row, col) {
  return ATTACKERS.every(([dr, dc]) => {
    const r = row + dr, c = col + dc;
    return !(r >= 0 && c >= 0 && c < board.length && board[r][c]);
  });
}

function display(board) {
  for (const row of board) {
    for (const k of row) write(k ? "K " : "X ");
    console.log();
  }
}

function knight(board, row, col, knights) {
  if (knights === 0) {
    if (++count === 1) display(board);
    return;
  }
  if (row === board.length - 1 && col === board.length) return;
  if (col === board.length) return knight(board, row + 1, 0, knights);
  if (isSafe(board, row, col)) {
    board[row][col] = true;
    knight(board, row, col + 1, knights - 1);
    board[row][col] = false;
  }
  knight(board, row, col + 1, knights);
}

knight(Array.from({ length: 4 }, () => Array(4).fill(false)), 0, 0, 4);
console.log("ways to place 4 knights on 4x4: " + count);
