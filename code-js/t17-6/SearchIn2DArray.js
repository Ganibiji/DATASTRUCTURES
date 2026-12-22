// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

const MIN_INT = -(2 ** 31); // Java's Integer.MIN_VALUE

function search(arr, target) {
  for (let row = 0; row < arr.length; row++) {
    const col = arr[row].indexOf(target);
    if (col !== -1) return [row, col];
  }
  return [-1, -1];
}
const max = arr => arr.flat().reduce((best, x) => Math.max(best, x), MIN_INT);

const arr = [[23, 4, 1], [18, 12, 3, 9], [78, 99, 34, 56], [18, 12]];
console.log(show(search(arr, 34)));
console.log(show(search(arr, 56)));
console.log(show(search(arr, 1000)));
console.log(max(arr));
console.log(max([[-5, -2], [-9]]));
console.log(MIN_INT);
