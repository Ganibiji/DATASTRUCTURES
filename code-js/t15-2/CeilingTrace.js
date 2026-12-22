const arr = [2, 3, 5, 9, 14, 16, 18];
const target = 15;
let s = 0, e = arr.length - 1;
while (s <= e) {
  const m = s + Math.floor((e - s) / 2);
  console.log(`s=${s} e=${e} m=${m} arr[m]=${arr[m]}`);
  if (target < arr[m]) e = m - 1;
  else if (target > arr[m]) s = m + 1;
  else break;
}
console.log(`loop ended: e=${e} s=${s}`);
console.log(`ceiling = ${arr[s]}, floor = ${arr[e]}`);
