// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function selection(arr, r, c, max) {
  if (r === 0) return;
  if (c < r) {
    selection(arr, r, c + 1, arr[c] > arr[max] ? c : max);
  } else {
    [arr[max], arr[r - 1]] = [arr[r - 1], arr[max]];
    selection(arr, r - 1, 0, 0);
  }
}

for (const arr of [[4, 3, 2, 1], [5, 1, 4, 2, 8, 0, 2], []]) {
  selection(arr, arr.length, 0, 0);
  console.log(show(arr));
}
