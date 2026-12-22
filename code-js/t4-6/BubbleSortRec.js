// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function bubble(arr, r, c) {
  if (r === 0) return;
  if (c < r) {
    if (arr[c] > arr[c + 1]) [arr[c], arr[c + 1]] = [arr[c + 1], arr[c]];
    bubble(arr, r, c + 1);
  } else {
    bubble(arr, r - 1, 0);
  }
}

for (const arr of [[4, 3, 2, 1], [1, 2, 3, 4, 5], [3, 1, 3, 2, 1], [9]]) {
  bubble(arr, arr.length - 1, 0);
  console.log(show(arr));
}
