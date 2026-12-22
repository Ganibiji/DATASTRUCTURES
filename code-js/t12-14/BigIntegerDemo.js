// JavaScript's BigInt is Java's BigInteger.
function factorial(n) {
  let ans = 1n;
  for (let i = 2n; i <= n; i++) ans *= i;
  return ans;
}

const c = 2345678654325678976543256789n;
const x = 4536789765432567897654356789n;
console.log("add       " + (c + x));
console.log("subtract  " + (c - x));
console.log("multiply  " + c * x);
console.log("divide    " + x / c);
console.log("remainder " + (x % c));
console.log("compare   " + (c < x ? -1 : c > x ? 1 : 0));
console.log("30!       " + factorial(30n));
