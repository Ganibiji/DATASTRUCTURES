// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function cycleSort(arr) {
  let i = 0;
  while (i < arr.length) {
    const correct = arr[i] - 1;
    if (arr[i] !== arr[correct]) [arr[i], arr[correct]] = [arr[correct], arr[i]];
    else i++;
  }
}

const arr = [3, 5, 2, 1, 4];
cycleSort(arr);
console.log(show(arr));
