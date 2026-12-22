function bruteForce(h) {
  let best = 0;
  for (let i = 0; i < h.length; i++) {
    let low = h[i];
    for (let j = i; j < h.length; j++) {
      low = Math.min(low, h[j]);
      best = Math.max(best, low * (j - i + 1));
    }
  }
  return best;
}

function withStack(h) {
  const stack = []; // indexes of bars with rising heights
  let best = 0;
  for (let i = 0; i <= h.length; i++) {
    const current = i === h.length ? 0 : h[i];
    while (stack.length && h[stack.at(-1)] > current) {
      const height = h[stack.pop()];
      const width = stack.length ? i - stack.at(-1) - 1 : i;
      best = Math.max(best, height * width);
    }
    stack.push(i);
  }
  return best;
}

const h = [2, 1, 5, 6, 2, 3];
console.log("brute force: " + bruteForce(h));
console.log("stack      : " + withStack(h));
