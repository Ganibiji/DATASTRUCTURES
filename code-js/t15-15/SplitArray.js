function splitArray(nums, m) {
  let start = Math.max(...nums);
  let end = nums.reduce((sum, n) => sum + n, 0);
  while (start < end) { // binary search on the answer
    const mid = start + Math.floor((end - start) / 2);
    let sum = 0, pieces = 1;
    for (const num of nums) {
      if (sum + num > mid) {
        sum = num;
        pieces++;
      } else {
        sum += num;
      }
    }
    if (pieces > m) start = mid + 1;
    else end = mid;
  }
  return end;
}

console.log(splitArray([7, 2, 5, 10, 8], 2));
console.log(splitArray([1, 2, 3, 4, 5], 2));
console.log(splitArray([3, 4, 1, 2], 4));
console.log(splitArray([3, 4, 1, 2], 1));
