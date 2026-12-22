// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function find(arr, target, index = 0) {
  if (index === arr.length) return false;
  return arr[index] === target || find(arr, target, index + 1);
}
function findIndex(arr, target, index = 0) {
  if (index === arr.length) return -1;
  return arr[index] === target ? index : findIndex(arr, target, index + 1);
}
function findIndexLast(arr, target, index = arr.length - 1) {
  if (index === -1) return -1;
  return arr[index] === target ? index : findIndexLast(arr, target, index - 1);
}

const list = [];
function findAllIndex(arr, target, index = 0) {
  if (index === arr.length) return;
  if (arr[index] === target) list.push(index);
  findAllIndex(arr, target, index + 1);
}

const arr = [2, 3, 1, 4, 4, 5];
console.log(find(arr, 4));
console.log(findIndex(arr, 4));
console.log(findIndexLast(arr, 4));
findAllIndex(arr, 4);
console.log(show(list));
console.log(`${find(arr, 9)} ${findIndex(arr, 9)} ${findIndexLast(arr, 9)}`);
console.log(find([], 1));
