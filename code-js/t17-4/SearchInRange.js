function linearSearch(arr, target, start, end) {
  for (let index = start; index <= end; index++) {
    if (arr[index] === target) return index;
  }
  return -1;
}

const arr = [18, 12, -7, 3, 14, 28];
console.log(linearSearch(arr, 3, 1, 4));
console.log(linearSearch(arr, 18, 1, 4));
console.log(linearSearch(arr, 3456, 1, 4));
