function count(n, c = 0) {
  if (n === 0) return c;
  return count(Math.trunc(n / 10), n % 10 === 0 ? c + 1 : c);
}

console.log(count(30204));
console.log(count(30210004));
console.log(count(123));
console.log(count(1000));
console.log(count(0) + "  <- edge case: the number 0 has one zero digit, but this returns 0");
