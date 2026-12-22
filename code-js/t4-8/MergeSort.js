// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function merge(first, second) {
  const mix = [];
  let i = 0, j = 0;
  while (i < first.length && j < second.length) {
    mix.push(first[i] < second[j] ? first[i++] : second[j++]);
  }
  return mix.concat(first.slice(i), second.slice(j));
}

function mergeSort(arr) {
  if (arr.length === 1) return arr;
  const mid = Math.floor(arr.length / 2);
  return merge(mergeSort(arr.slice(0, mid)), mergeSort(arr.slice(mid)));
}

console.log(show(mergeSort([5, 4, 3, 2, 1])));
console.log(show(mergeSort([8, 3, 4, 12, 5, 6])));
console.log(show(merge([3, 5, 9, 19, 32], [4, 6, 8])));
console.log(show(mergeSort([2, 2, 1, 1])));
console.log(show(mergeSort([7])));
