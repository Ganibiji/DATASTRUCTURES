function count(r, c) {
  if (r === 1 || c === 1) return 1;
  return count(r - 1, c) + count(r, c - 1);
}

console.log(count(3, 3));
console.log(count(2, 2));
console.log(count(1, 5));
console.log(count(3, 7));
