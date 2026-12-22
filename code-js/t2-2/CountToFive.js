function print(n) {
  console.log(n);
  if (n === 5) return;
  print(n + 1);
}

let calls = 0;
function noBase(n) {
  calls++;
  noBase(n + 1);
}

function printUpTo(n, limit) {
  if (n > limit) return;
  console.log(n);
  printUpTo(n + 1, limit);
}

print(1);
console.log("--- printUpTo(3, 6) ---");
printUpTo(3, 6);
try {
  noBase(1);
} catch (e) {
  if (!(e instanceof RangeError)) throw e; // JavaScript's stack overflow
  console.log("StackOverflowError caught; made many calls: " + (calls > 1000));
}
