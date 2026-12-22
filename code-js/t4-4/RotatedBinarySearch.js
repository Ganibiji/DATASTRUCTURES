function search(arr, target, s = 0, e = arr.length - 1) {
  if (s > e) return -1;
  const m = s + Math.floor((e - s) / 2);
  if (arr[m] === target) return m;
  if (arr[s] <= arr[m]) { // left half is sorted
    if (target >= arr[s] && target <= arr[m]) return search(arr, target, s, m - 1);
    return search(arr, target, m + 1, e);
  }
  if (target >= arr[m] && target <= arr[e]) return search(arr, target, m + 1, e);
  return search(arr, target, s, m - 1);
}

const arr = [5, 6, 7, 8, 9, 1, 2, 3];
console.log(search(arr, 8));
for (const v of arr) {
  if (arr[search(arr, v)] !== v) console.log("BUG for " + v);
}
console.log(search(arr, 4));
console.log(search([3, 1], 1));
console.log(search([1, 2, 3, 4], 3));
