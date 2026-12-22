// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function path(p, r, c) {
  if (r === 1 && c === 1) {
    console.log(p);
    return;
  }
  if (r > 1) path(p + "D", r - 1, c);
  if (c > 1) path(p + "R", r, c - 1);
}
function pathRet(p, r, c) {
  if (r === 1 && c === 1) return [p];
  const list = [];
  if (r > 1) list.push(...pathRet(p + "D", r - 1, c));
  if (c > 1) list.push(...pathRet(p + "R", r, c - 1));
  return list;
}
function pathRetDiagonal(p, r, c) {
  if (r === 1 && c === 1) return [p];
  const list = [];
  if (r > 1 && c > 1) list.push(...pathRetDiagonal(p + "D", r - 1, c - 1));
  if (r > 1) list.push(...pathRetDiagonal(p + "V", r - 1, c));
  if (c > 1) list.push(...pathRetDiagonal(p + "H", r, c - 1));
  return list;
}

path("", 3, 3);
console.log(show(pathRet("", 3, 3)));
console.log(show(pathRetDiagonal("", 3, 3)));
console.log(pathRetDiagonal("", 3, 3).length + " paths with diagonals");
