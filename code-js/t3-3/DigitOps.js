function sum(n) {
  if (n === 0) return 0;
  return (n % 10) + sum(Math.trunc(n / 10));
}
function prod(n) {
  if (n % 10 === n) return n;
  return (n % 10) * prod(Math.trunc(n / 10));
}

console.log("sum(1342)  = " + sum(1342));
console.log("prod(1342) = " + prod(1342));
console.log("sum(0)     = " + sum(0));
console.log("prod(7)    = " + prod(7));
console.log("prod(1002) = " + prod(1002));
