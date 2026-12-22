function binarySearch(arr, target, start, end) {
  while (start <= end) {
    const mid = start + Math.floor((end - start) / 2);
    if (target < arr[mid]) end = mid - 1;
    else if (target > arr[mid]) start = mid + 1;
    else return mid;
  }
  return -1;
}
function ans(arr, target) {
  let start = 0, end = 1;
  while (end < arr.length && target > arr[end]) { // double the window
    const newStart = end + 1;
    end = end + (end - start + 1) * 2;
    start = newStart;
  }
  return binarySearch(arr, target, start, Math.min(end, arr.length - 1));
}

const arr = [3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170];
console.log(ans(arr, 10));
console.log(ans(arr, 170));
console.log(ans(arr, 4));
