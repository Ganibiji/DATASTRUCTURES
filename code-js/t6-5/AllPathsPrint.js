// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function allPathPrint(p, maze, r, c, path, step) {
  if (r === maze.length - 1 && c === maze[0].length - 1) {
    path[r][c] = step;
    for (const row of path) console.log(show(row));
    console.log(p);
    console.log();
    return;
  }
  if (!maze[r][c]) return;
  maze[r][c] = false;
  path[r][c] = step;
  if (r < maze.length - 1) allPathPrint(p + "D", maze, r + 1, c, path, step + 1);
  if (c < maze[0].length - 1) allPathPrint(p + "R", maze, r, c + 1, path, step + 1);
  if (r > 0) allPathPrint(p + "U", maze, r - 1, c, path, step + 1);
  if (c > 0) allPathPrint(p + "L", maze, r, c - 1, path, step + 1);
  maze[r][c] = true;
  path[r][c] = 0;
}

const board = Array.from({ length: 3 }, () => Array(3).fill(true));
const path = Array.from({ length: 3 }, () => Array(3).fill(0));
allPathPrint("", board, 0, 0, path, 1);
