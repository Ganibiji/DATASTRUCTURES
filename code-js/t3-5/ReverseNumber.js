let sum = 0;
function rev1(n) {
  if (n === 0) return;
  sum = sum * 10 + (n % 10);
  rev1(Math.trunc(n / 10));
}

function helper(n, digits) {
  if (n % 10 === n) return n;
  return (n % 10) * 10 ** (digits - 1) + helper(Math.trunc(n / 10), digits - 1);
}
const rev2 = n => helper(n, String(n).length);

function rev3(n, acc = 0) {
  if (n === 0) return acc;
  return rev3(Math.trunc(n / 10), acc * 10 + (n % 10));
}

rev1(1234);
console.log("rev1(1234) = " + sum);
sum = 0;
rev1(1200);
console.log("rev1(1200) = " + sum);
console.log("rev2(1234) = " + rev2(1234));
console.log("rev2(1200) = " + rev2(1200));
console.log("rev3(1234) = " + rev3(1234));
console.log("rev3(0)    = " + rev3(0));
