function proceduralStyle(nums) {
  let total = 0;
  for (const n of nums) {
    if (n % 2 === 0) total += n * n;
  }
  return total;
}

function functionalStyle(nums) {
  return nums
    .filter(n => n % 2 === 0)
    .map(n => n * n)
    .reduce((sum, n) => sum + n, 0);
}

class SquareSummer {
  #data = [];
  add(n) { this.#data.push(n); }
  sumOfEvenSquares() { return proceduralStyle(this.#data); }
}

const nums = [1, 2, 3, 4, 5, 6];
console.log("Procedural : " + proceduralStyle(nums));
console.log("Functional : " + functionalStyle(nums));
const s = new SquareSummer();
for (const n of nums) s.add(n);
console.log("Object-Oriented: " + s.sumOfEvenSquares());
const a = 10;
console.log("a = " + a);
