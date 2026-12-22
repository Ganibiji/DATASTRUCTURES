// returns [index if found or -1, start, end] after the search
function search(arr, target) {
  let start = 0, end = arr.length - 1;
  while (start <= end) {
    const mid = start + Math.floor((end - start) / 2);
    if (target < arr[mid]) end = mid - 1;
    else if (target > arr[mid]) start = mid + 1;
    else return [mid, start, end];
  }
  return [-1, start, end];
}
function ceiling(arr, target) {
  const [found, start] = search(arr, target);
  if (found !== -1) return found;
  return start === arr.length ? -1 : start;
}
function floor(arr, target) {
  const [found, , end] = search(arr, target);
  return found !== -1 ? found : end;
}

const arr = [2, 3, 5, 9, 14, 16, 18];
for (const t of [1, 4, 9, 15, 19]) {
  console.log(`target ${t}: ceiling index ${ceiling(arr, t)}, floor index ${floor(arr, t)}`);
}
