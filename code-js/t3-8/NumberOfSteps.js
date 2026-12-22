function numberOfSteps(num, steps = 0) {
  if (num === 0) return steps;
  return numberOfSteps(num % 2 === 0 ? num / 2 : num - 1, steps + 1);
}

for (const n of [14, 8, 123, 0, 41]) console.log(numberOfSteps(n));
