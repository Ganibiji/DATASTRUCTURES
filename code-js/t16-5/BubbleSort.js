// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function bubble(arr) {
  for (let i = 0; i < arr.length; i++) {
    let swapped = false;
    for (let j = 1; j < arr.length - i; j++) {
      if (arr[j] < arr[j - 1]) {
        [arr[j], arr[j - 1]] = [arr[j - 1], arr[j]];
        swapped = true;
      }
    }
    if (!swapped) break;
  }
}

for (const a of [[3, 1, 5, 4, 2], [1, 2, 3, 4, 5], [5, 4, 3, 2, 1]]) {
  bubble(a);
  console.log(show(a));
}
