function digits(num) {
  num = Math.abs(num);
  if (num === 0) return 1;
  let count = 0;
  for (; num > 0; num = Math.trunc(num / 10)) count++;
  return count;
}
const digits2 = num => String(Math.abs(num)).length;
const even = num => digits(num) % 2 === 0;
const findNumbers = nums => nums.filter(even).length;

console.log(findNumbers([12, 345, 2, 6, 7896]));
console.log(findNumbers([555, 901, 482, 1771]));
console.log(`${digits(54637)} ${digits2(54637)}`);
console.log(`${digits(0)} ${digits2(-120)}`);
