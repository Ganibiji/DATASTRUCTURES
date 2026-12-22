// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function search(matrix, target) {
  let r = 0, c = matrix.length - 1; // assumes a square matrix, as the Java does
  while (r < matrix.length && c >= 0) {
    if (matrix[r][c] === target) return [r, c];
    if (matrix[r][c] < target) r++;
    else c--;
  }
  return [-1, -1];
}

const arr = [[10, 20, 30, 40], [15, 25, 35, 45], [28, 29, 37, 49], [33, 34, 38, 50]];
console.log(show(search(arr, 49)));
console.log(show(search(arr, 37)));
console.log(show(search(arr, 99)));
