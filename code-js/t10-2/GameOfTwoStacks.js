// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

// The version from the course: it has a bug (second branch adds a[0]), kept for comparison.
function course(x, a, b, sum = 0, count = 0) {
  if (sum > x) return count;
  if (!a.length || !b.length) return count;
  return Math.max(
    course(x, a.slice(1), b, sum + a[0], count + 1),
    course(x, a, b.slice(1), sum + a[0], count + 1));
}

function fixed(x, a, b, i = 0, j = 0, sum = 0) {
  let best = i + j;
  if (i < a.length && sum + a[i] <= x) best = Math.max(best, fixed(x, a, b, i + 1, j, sum + a[i]));
  if (j < b.length && sum + b[j] <= x) best = Math.max(best, fixed(x, a, b, i, j + 1, sum + b[j]));
  return best;
}

function fast(x, a, b) {
  let i = 0, sum = 0;
  while (i < a.length && sum + a[i] <= x) sum += a[i++];
  let best = i;
  for (let j = 0; j < b.length; j++) {
    sum += b[j];
    while (sum > x && i > 0) sum -= a[--i];
    if (sum > x) break;
    best = Math.max(best, i + j + 1);
  }
  return best;
}

function report(x, a, b) {
  console.log(`x=${x} a=${show(a)} b=${show(b)} -> course=${course(x, a, b) - 1} fixed=${fixed(x, a, b)} fast=${fast(x, a, b)}`);
}

report(10, [4, 2, 4, 6, 1], [2, 1, 8, 5]);
report(3, [5], [1, 1, 1]);
report(10, [1, 1], []);
