function allPath(p, maze, r, c) {
  if (r === maze.length - 1 && c === maze[0].length - 1) {
    console.log(p);
    return;
  }
  if (!maze[r][c]) return;
  maze[r][c] = false; // mark
  if (r < maze.length - 1) allPath(p + "D", maze, r + 1, c);
  if (c < maze[0].length - 1) allPath(p + "R", maze, r, c + 1);
  if (r > 0) allPath(p + "U", maze, r - 1, c);
  if (c > 0) allPath(p + "L", maze, r, c - 1);
  maze[r][c] = true; // unmark
}

const board = Array.from({ length: 3 }, () => Array(3).fill(true));
allPath("", board, 0, 0);
