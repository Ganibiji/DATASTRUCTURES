// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function findAllIndex(arr, target, index, list) {
  if (index === arr.length) return list;
  if (arr[index] === target) list.push(index);
  return findAllIndex(arr, target, index + 1, list);
}
function findAllIndex2(arr, target, index) {
  const list = [];
  if (index === arr.length) return list;
  if (arr[index] === target) list.push(index);
  list.push(...findAllIndex2(arr, target, index + 1));
  return list;
}
function findAllIndex3(arr, target, index) {
  if (index === arr.length) return [];
  const below = findAllIndex3(arr, target, index + 1);
  if (arr[index] === target) below.unshift(index);
  return below;
}

const arr = [1, 2, 3, 4, 4, 8];
console.log(show(findAllIndex(arr, 4, 0, [])));
console.log(show(findAllIndex2(arr, 4, 0)));
console.log(show(findAllIndex3(arr, 4, 0)));
console.log(show(findAllIndex2(arr, 7, 0)) + " (not present)");
const shared = [];
findAllIndex(arr, 4, 0, shared);
findAllIndex(arr, 4, 0, shared);
console.log(show(shared) + " (list reused by mistake)");
