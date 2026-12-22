function findPeakElement(arr) {
  let start = 0, end = arr.length - 1;
  while (start < end) {
    const mid = start + Math.floor((end - start) / 2);
    if (arr[mid] > arr[mid + 1]) end = mid;
    else start = mid + 1;
  }
  return start;
}

console.log(findPeakElement([1, 2, 3, 1]));
console.log(findPeakElement([0, 2, 5, 9, 7, 4, 1]));
