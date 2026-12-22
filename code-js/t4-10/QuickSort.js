// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function sort(nums, low = 0, hi = nums.length - 1) {
  if (low >= hi) return;
  let s = low, e = hi;
  const pivot = nums[s + Math.floor((e - s) / 2)];
  while (s <= e) {
    while (nums[s] < pivot) s++;
    while (nums[e] > pivot) e--;
    if (s <= e) {
      [nums[s], nums[e]] = [nums[e], nums[s]];
      s++;
      e--;
    }
  }
  sort(nums, low, e);
  sort(nums, s, hi);
}

for (const arr of [[5, 4, 3, 2, 1], [10, 80, 30, 90, 40, 50, 70], [3, 1, 3, 3, 2, 1, 3], [1], []]) {
  sort(arr);
  console.log(show(arr));
}
