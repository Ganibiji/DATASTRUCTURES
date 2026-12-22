function search(arr, target, s, e) {
  if (s > e) return -1;
  const m = s + Math.floor((e - s) / 2);
  if (arr[m] === target) return m;
  if (target < arr[m]) return search(arr, target, s, m - 1);
  return search(arr, target, m + 1, e);
}

function traced(arr, target, s, e, level) {
  const pad = "  ".repeat(level);
  if (s > e) {
    console.log(`${pad}s=${s} e=${e} -> empty, return -1`);
    return -1;
  }
  const m = s + Math.floor((e - s) / 2);
  console.log(`${pad}s=${s} m=${m} e=${e} arr[m]=${arr[m]}`);
  if (arr[m] === target) return m;
  if (target < arr[m]) return traced(arr, target, s, m - 1, level + 1);
  return traced(arr, target, m + 1, e, level + 1);
}

const arr = [1, 2, 3, 4, 55, 66, 78];
for (const target of [4, 78, 1, 5]) console.log(search(arr, target, 0, arr.length - 1));
console.log(search([], 5, 0, -1));
traced(arr, 66, 0, arr.length - 1, 0);
