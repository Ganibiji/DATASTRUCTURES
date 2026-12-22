// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function findDisappearedNumbers(nums) {
  let i = 0;
  while (i < nums.length) {
    const correct = nums[i] - 1;
    if (nums[i] !== nums[correct]) [nums[i], nums[correct]] = [nums[correct], nums[i]];
    else i++;
  }
  const ans = [];
  nums.forEach((v, index) => { if (v !== index + 1) ans.push(index + 1); });
  return ans;
}

console.log(show(findDisappearedNumbers([4, 3, 2, 7, 8, 2, 3, 1])));
console.log(show(findDisappearedNumbers([1, 1])));
