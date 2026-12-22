// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function mergeInPlace(arr, s, m, e) {
  const mix = [];
  let i = s, j = m;
  while (i < m && j < e) mix.push(arr[i] < arr[j] ? arr[i++] : arr[j++]);
  while (i < m) mix.push(arr[i++]);
  while (j < e) mix.push(arr[j++]);
  for (let l = 0; l < mix.length; l++) arr[s + l] = mix[l];
}

function mergeSortInPlace(arr, s, e) { // e is excluded
  if (e - s === 1) return;
  const mid = Math.floor((s + e) / 2);
  mergeSortInPlace(arr, s, mid);
  mergeSortInPlace(arr, mid, e);
  mergeInPlace(arr, s, mid, e);
}

const arr = [5, 4, 3, 2, 1];
mergeSortInPlace(arr, 0, arr.length);
console.log(show(arr));
const arr2 = [8, 3, 4, 12, 5, 6];
mergeSortInPlace(arr2, 0, arr2.length);
console.log(show(arr2));
const part = [9, 8, 7, 6, 5, 4];
mergeSortInPlace(part, 1, 5);
console.log(show(part));
