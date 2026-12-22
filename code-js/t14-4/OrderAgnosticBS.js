function orderAgnosticBS(arr, target) {
  if (!arr.length) return -1;
  let start = 0, end = arr.length - 1;
  const isAsc = arr[start] < arr[end];
  while (start <= end) {
    const mid = start + Math.floor((end - start) / 2);
    if (arr[mid] === target) return mid;
    if (isAsc ? target < arr[mid] : target > arr[mid]) end = mid - 1;
    else start = mid + 1;
  }
  return -1;
}

console.log(orderAgnosticBS([-18, -12, -4, 0, 2, 3, 4, 15, 16, 18, 22, 45, 89], 22));
console.log(orderAgnosticBS([90, 75, 18, 12, 6, 4, 3, 1], 75));
console.log(orderAgnosticBS([], 1));
