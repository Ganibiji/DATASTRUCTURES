// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function findErrorNums(arr) {
  let i = 0;
  while (i < arr.length) {
    const correct = arr[i] - 1;
    if (arr[i] !== arr[correct]) [arr[i], arr[correct]] = [arr[correct], arr[i]];
    else i++;
  }
  const index = arr.findIndex((v, k) => v !== k + 1);
  return index === -1 ? [-1, -1] : [arr[index], index + 1];
}

console.log(show(findErrorNums([1, 2, 2, 4])));
console.log(show(findErrorNums([2, 1, 4, 2, 6, 5])));
console.log(show(findErrorNums([1, 1])));
