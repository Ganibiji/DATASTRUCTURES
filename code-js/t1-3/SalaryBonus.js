function salaryWithBonus(salary) {
  return salary > 10000 ? salary + 2000 : salary + 1000;
}

for (const s of [8000, 10000, 10001, 25000]) {
  console.log(`salary ${s} -> ${salaryWithBonus(s)}`);
}
