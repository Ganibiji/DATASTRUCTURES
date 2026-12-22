function missingNumber(arr) {
  let i = 0;
  while (i < arr.length) {
    const correct = arr[i]; // value v belongs at index v
    if (arr[i] < arr.length && arr[i] !== arr[correct]) [arr[i], arr[correct]] = [arr[correct], arr[i]];
    else i++;
  }
  const index = arr.findIndex((v, k) => v !== k);
  return index === -1 ? arr.length : index;
}

console.log(missingNumber([4, 0, 2, 1]));
console.log(missingNumber([1, 0, 3, 2]));
console.log(missingNumber([3, 0, 1]));
