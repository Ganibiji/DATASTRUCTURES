// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function sort(arr) {
  let i = 0, swaps = 0, steps = 0;
  while (i < arr.length) {
    steps++;
    const correct = arr[i] - 1;
    if (arr[i] !== arr[correct]) {
      [arr[i], arr[correct]] = [arr[correct], arr[i]];
      swaps++;
    } else {
      i++;
    }
  }
  return { swaps, steps };
}

for (const arr of [[3, 5, 2, 1, 4], [5, 4, 3, 2, 1], [1, 2, 3, 4, 5]]) {
  const { swaps, steps } = sort(arr);
  console.log(`${show(arr)} swaps=${swaps} loop steps=${steps} (N=${arr.length})`);
}
