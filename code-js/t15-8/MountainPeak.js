function peakIndex(arr) {
  let start = 0, end = arr.length - 1;
  while (start < end) {
    const mid = start + Math.floor((end - start) / 2);
    if (arr[mid] > arr[mid + 1]) end = mid;
    else start = mid + 1;
  }
  return start;
}

console.log(peakIndex([0, 1, 0]));
console.log(peakIndex([0, 2, 1, 0]));
console.log(peakIndex([1, 2, 3, 5, 7, 6, 3, 2]));
