// asIntN(64) reproduces the overflow of Java's long.
function fact(n) {
  if (n <= 1) return 1n;
  return BigInt.asIntN(64, BigInt(n) * fact(n - 1));
}
function sum(n) {
  if (n <= 0) return 0;
  return n + sum(n - 1);
}

console.log("5! = " + fact(5));
console.log("0! = " + fact(0));
console.log("20! = " + fact(20));
console.log("21! overflows long: " + fact(21));
console.log("sum(5) = " + sum(5));
console.log("sum(0) = " + sum(0));
