const write = text => process.stdout.write(String(text));

let calls = 0;
function fibo(n) {
  calls++;
  if (n < 2) return n;
  return fibo(n - 1) + fibo(n - 2);
}

// BigInt keeps large values exact.
function fiboMemo(n, memo = new Map()) {
  if (n < 2) return BigInt(n);
  if (memo.has(n)) return memo.get(n);
  const v = fiboMemo(n - 1, memo) + fiboMemo(n - 2, memo);
  memo.set(n, v);
  return v;
}

for (let i = 0; i <= 10; i++) write(fibo(i) + " ");
console.log();
calls = 0;
console.log("fibo(7) = " + fibo(7));
console.log("calls for fibo(7) = " + calls);
calls = 0;
fibo(5);
console.log("calls for fibo(5) = " + calls);
console.log("fiboMemo(50) = " + fiboMemo(50));
