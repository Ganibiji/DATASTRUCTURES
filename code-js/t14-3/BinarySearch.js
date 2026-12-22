function binarySearch(arr, target) {
  let start = 0, end = arr.length - 1;
  while (start <= end) {
    const mid = start + Math.floor((end - start) / 2);
    if (target < arr[mid]) end = mid - 1;
    else if (target > arr[mid]) start = mid + 1;
    else return mid;
  }
  return -1;
}

const arr = [-18, -12, -4, 0, 2, 3, 4, 15, 16, 18, 22, 45, 89];
console.log(binarySearch(arr, 22));
console.log(binarySearch(arr, 5));
const start = 1_500_000_000, end = 2_000_000_000;
// "| 0" cuts to 32 bits, so this overflows like Java's int
console.log("(start + end) / 2       = " + Math.trunc(((start + end) | 0) / 2));
console.log("start + (end - start)/2 = " + (start + Math.floor((end - start) / 2)));
