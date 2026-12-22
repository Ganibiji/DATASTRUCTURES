function findPivot(arr) {
  let start = 0, end = arr.length - 1;
  while (start <= end) {
    const mid = start + Math.floor((end - start) / 2);
    if (mid < end && arr[mid] > arr[mid + 1]) return mid;
    if (mid > start && arr[mid] < arr[mid - 1]) return mid - 1;
    if (arr[mid] <= arr[start]) end = mid - 1;
    else start = mid + 1;
  }
  return -1;
}
const countRotations = arr => findPivot(arr) + 1;

console.log(countRotations([4, 5, 6, 7, 0, 1, 2]));
console.log(countRotations([15, 18, 2, 3, 6, 12]));
console.log(countRotations([1, 2, 3, 4]));
