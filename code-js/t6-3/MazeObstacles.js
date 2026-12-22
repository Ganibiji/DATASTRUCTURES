function pathRestrictions(p, maze, r, c) {
  if (r === maze.length - 1 && c === maze[0].length - 1) {
    console.log(p);
    return;
  }
  if (!maze[r][c]) return;
  if (r < maze.length - 1) pathRestrictions(p + "D", maze, r + 1, c);
  if (c < maze[0].length - 1) pathRestrictions(p + "R", maze, r, c + 1);
}

const board = [
  [true, true, true],
  [true, false, true],
  [true, true, true],
];
pathRestrictions("", board, 0, 0);
console.log("--- no obstacle ---");
const open = Array.from({ length: 3 }, () => Array(3).fill(true));
pathRestrictions("", open, 0, 0);
