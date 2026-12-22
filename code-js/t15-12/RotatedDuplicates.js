function findPivotWithDuplicates(arr) {
  let start = 0, end = arr.length - 1;
  while (start <= end) {
    const mid = start + Math.floor((end - start) / 2);
    if (mid < end && arr[mid] > arr[mid + 1]) return mid;
    if (mid > start && arr[mid] < arr[mid - 1]) return mid - 1;
    if (arr[mid] === arr[start] && arr[mid] === arr[end]) {
      // skip the duplicates, checking they are not the pivot
      if (arr[start] > arr[start + 1]) return start;
      start++;
      if (arr[end] < arr[end - 1]) return end - 1;
      end--;
    } else if (arr[start] < arr[mid] || (arr[start] === arr[mid] && arr[mid] > arr[end])) {
      start = mid + 1;
    } else {
      end = mid - 1;
    }
  }
  return -1;
}

for (const arr of [[2, 9, 2, 2, 2], [2, 2, 2, 2, 9], [4, 5, 6, 7, 0, 1, 2], [3, 3, 3, 1, 2, 3], [1, 2, 3, 4]]) {
  console.log(findPivotWithDuplicates(arr));
}
