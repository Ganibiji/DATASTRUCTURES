function peak(arr) {
  let s = 0, e = arr.length - 1;
  while (s < e) {
    const m = s + Math.floor((e - s) / 2);
    if (arr[m] > arr[m + 1]) e = m;
    else s = m + 1;
  }
  return s;
}
function orderAgnosticBS(arr, target, start, end) {
  const isAsc = arr[start] < arr[end];
  while (start <= end) {
    const mid = start + Math.floor((end - start) / 2);
    if (arr[mid] === target) return mid;
    if (isAsc ? target < arr[mid] : target > arr[mid]) end = mid - 1;
    else start = mid + 1;
  }
  return -1;
}
function search(arr, target) {
  const p = peak(arr);
  const firstTry = orderAgnosticBS(arr, target, 0, p);
  if (firstTry !== -1) return firstTry;
  return orderAgnosticBS(arr, target, p + 1, arr.length - 1);
}

const arr = [1, 2, 3, 4, 5, 3, 1];
console.log(search(arr, 3));
console.log(search(arr, 1));
console.log(search(arr, 9));
