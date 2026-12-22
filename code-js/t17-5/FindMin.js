function min(arr) {
  let ans = arr[0];
  for (let i = 1; i < arr.length; i++) if (arr[i] < ans) ans = arr[i];
  return ans;
}

console.log(min([18, 12, -7, 3, 14, 28]));
console.log(min([5]));
console.log(min([-3, -9, -1]));
