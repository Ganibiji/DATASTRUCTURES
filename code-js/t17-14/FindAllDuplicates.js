// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function findDuplicates(arr) {
  let i = 0;
  while (i < arr.length) {
    const correct = arr[i] - 1;
    if (arr[i] !== arr[correct]) [arr[i], arr[correct]] = [arr[correct], arr[i]];
    else i++;
  }
  return arr.filter((v, index) => v !== index + 1);
}

console.log(show(findDuplicates([4, 3, 2, 7, 8, 2, 3, 1])));
console.log(show(findDuplicates([1, 1, 2])));
console.log(show(findDuplicates([1])));
