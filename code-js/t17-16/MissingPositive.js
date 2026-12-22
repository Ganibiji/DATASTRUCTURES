function firstMissingPositive(arr) {
  let i = 0;
  while (i < arr.length) {
    const correct = arr[i] - 1;
    if (arr[i] > 0 && arr[i] <= arr.length && arr[i] !== arr[correct]) {
      [arr[i], arr[correct]] = [arr[correct], arr[i]];
    } else {
      i++;
    }
  }
  const index = arr.findIndex((v, k) => v !== k + 1);
  return index === -1 ? arr.length + 1 : index + 1;
}

console.log(firstMissingPositive([3, 4, -1, 1]));
console.log(firstMissingPositive([1, 2, 0]));
console.log(firstMissingPositive([3, 4, 2, 1]));
console.log(firstMissingPositive([7, 8, 9]));
