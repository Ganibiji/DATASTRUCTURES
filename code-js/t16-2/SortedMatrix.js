// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function binarySearch(matrix, row, cStart, cEnd, target) {
  while (cStart <= cEnd) {
    const mid = cStart + Math.floor((cEnd - cStart) / 2);
    if (matrix[row][mid] === target) return [row, mid];
    if (matrix[row][mid] < target) cStart = mid + 1;
    else cEnd = mid - 1;
  }
  return [-1, -1];
}

function search(matrix, target) {
  const rows = matrix.length, cols = matrix[0].length;
  if (rows === 1) return binarySearch(matrix, 0, 0, cols - 1, target);
  let rStart = 0, rEnd = rows - 1;
  const cMid = Math.floor(cols / 2);
  while (rStart < rEnd - 1) { // narrow down to two rows
    const mid = rStart + Math.floor((rEnd - rStart) / 2);
    if (matrix[mid][cMid] === target) return [mid, cMid];
    if (matrix[mid][cMid] < target) rStart = mid;
    else rEnd = mid;
  }
  if (matrix[rStart][cMid] === target) return [rStart, cMid];
  if (matrix[rStart + 1][cMid] === target) return [rStart + 1, cMid];
  if (target <= matrix[rStart][cMid - 1]) return binarySearch(matrix, rStart, 0, cMid - 1, target);
  if (target >= matrix[rStart][cMid + 1] && target <= matrix[rStart][cols - 1])
    return binarySearch(matrix, rStart, cMid + 1, cols - 1, target);
  if (target <= matrix[rStart + 1][cMid - 1]) return binarySearch(matrix, rStart + 1, 0, cMid - 1, target);
  return binarySearch(matrix, rStart + 1, cMid + 1, cols - 1, target);
}

const arr = [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12], [13, 14, 15, 16]];
for (const t of [2, 6, 11, 16, 1, 14, 17]) console.log(`${t} -> ${show(search(arr, t))}`);
