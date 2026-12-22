function rev(n, acc) {
  if (n === 0) return acc;
  return rev(Math.trunc(n / 10), acc * 10 + (n % 10));
}
const palin = n => n === rev(n, 0);

function palinStr(s, lo = 0, hi = s.length - 1) {
  if (lo >= hi) return true;
  if (s[lo] !== s[hi]) return false;
  return palinStr(s, lo + 1, hi - 1);
}

for (const n of [1, 12321, 1221, 123, 10, 0]) {
  console.log(`${n} -> ${palin(n)} / ${palinStr(String(n))}`);
}
