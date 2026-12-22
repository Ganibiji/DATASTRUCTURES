function floorIndex(arr, target) {
  let ans = -1;
  for (let i = 0; i < arr.length && arr[i] <= target; i++) ans = i;
  return ans;
}

const arr = [2, 3, 5, 9, 14, 16, 18];
console.log(arr[floorIndex(arr, 15)]);
console.log(floorIndex(arr, 1));
