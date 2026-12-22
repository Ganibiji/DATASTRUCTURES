function findDuplicate(arr) {
  let i = 0;
  while (i < arr.length) {
    if (arr[i] === i + 1) {
      i++;
      continue;
    }
    const correct = arr[i] - 1;
    if (arr[i] === arr[correct]) return arr[i];
    [arr[i], arr[correct]] = [arr[correct], arr[i]];
  }
  return -1;
}

console.log(findDuplicate([1, 3, 4, 2, 2]));
console.log(findDuplicate([3, 1, 3, 4, 2]));
console.log(findDuplicate([2, 2, 2, 2, 2]));
