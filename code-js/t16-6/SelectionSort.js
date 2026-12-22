// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function getMaxIndex(arr, start, end) {
  let max = start;
  for (let i = start; i <= end; i++) if (arr[max] < arr[i]) max = i;
  return max;
}
function selection(arr) {
  for (let i = 0; i < arr.length; i++) {
    const last = arr.length - i - 1;
    const maxIndex = getMaxIndex(arr, 0, last);
    [arr[maxIndex], arr[last]] = [arr[last], arr[maxIndex]];
  }
}

for (const a of [[4, 5, 1, 2, 3], [2, -32, 0, 78, 1]]) {
  selection(a);
  console.log(show(a));
}
