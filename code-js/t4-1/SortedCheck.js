function sorted(arr, index = 0) {
  if (index >= arr.length - 1) return true;
  return arr[index] < arr[index + 1] && sorted(arr, index + 1);
}
function sortedNonDecreasing(arr, index = 0) {
  if (index >= arr.length - 1) return true;
  return arr[index] <= arr[index + 1] && sortedNonDecreasing(arr, index + 1);
}

console.log(sorted([1, 2, 3, 5, 6, 8]));
console.log(sorted([1, 2, 3, 5, 16, 8]));
console.log(sorted([1, 2, 2, 3]) + " (duplicates, strict)");
console.log(sortedNonDecreasing([1, 2, 2, 3]) + " (duplicates, non-decreasing)");
console.log(sorted([]) + " (empty)");
console.log(sorted([7]) + " (one element)");
