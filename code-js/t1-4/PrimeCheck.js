function slow(n) {
  if (n <= 1) return "neither prime nor composite";
  for (let c = 2; c < n; c++) {
    if (n % c === 0) return "not prime";
  }
  return "prime";
}

function fast(n) {
  if (n <= 1) return "neither prime nor composite";
  for (let c = 2; c * c <= n; c++) {
    if (n % c === 0) return "not prime";
  }
  return "prime";
}

for (const n of [-5, 0, 1, 2, 3, 4, 16, 17, 36, 97, 100]) {
  console.log(`${n}: ${fast(n)}${fast(n) === slow(n) ? "" : "  MISMATCH"}`);
}
console.log(999_999_937 + ": " + fast(999_999_937));
