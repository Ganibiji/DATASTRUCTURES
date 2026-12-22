// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function insertion(arr) {
  for (let i = 0; i < arr.length - 1; i++) {
    for (let j = i + 1; j > 0 && arr[j] < arr[j - 1]; j--) {
      [arr[j], arr[j - 1]] = [arr[j - 1], arr[j]];
    }
  }
}

for (const a of [[5, 3, 4, 1, 2], [3, 4, 5, 1, 2]]) {
  insertion(a);
  console.log(show(a));
}
