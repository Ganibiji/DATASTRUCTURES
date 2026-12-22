function steps(n) {
  let k = 0;
  for (; n > 0; n = Math.floor(n / 2)) k++;
  return k;
}

for (const n of [10, 1_000, 1_000_000, 1_000_000_000]) {
  console.log(`n=${n}  linear: ${n}  binary: ${steps(n)}`);
}
