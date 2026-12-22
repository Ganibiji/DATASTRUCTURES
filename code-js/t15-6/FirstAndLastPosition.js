// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function search(nums, target, findStartIndex) {
  let ans = -1, start = 0, end = nums.length - 1;
  while (start <= end) {
    const mid = start + Math.floor((end - start) / 2);
    if (target < nums[mid]) end = mid - 1;
    else if (target > nums[mid]) start = mid + 1;
    else {
      ans = mid;
      if (findStartIndex) end = mid - 1;
      else start = mid + 1;
    }
  }
  return ans;
}
const searchRange = (nums, target) => [search(nums, target, true), search(nums, target, false)];

console.log(show(searchRange([5, 7, 7, 7, 7, 8, 8, 10], 7)));
console.log(show(searchRange([5, 7, 7, 8, 8, 10], 8)));
console.log(show(searchRange([5, 7, 7, 8, 8, 10], 6)));
