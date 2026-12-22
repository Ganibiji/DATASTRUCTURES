function nextGreatestLetter(letters, target) {
  let start = 0, end = letters.length - 1;
  while (start <= end) {
    const mid = start + Math.floor((end - start) / 2);
    if (target < letters[mid]) end = mid - 1;
    else start = mid + 1;
  }
  return letters[start % letters.length]; // wraps around
}

const letters = ["c", "f", "j"];
console.log(nextGreatestLetter(letters, "a"));
console.log(nextGreatestLetter(letters, "c"));
console.log(nextGreatestLetter(letters, "j"));
