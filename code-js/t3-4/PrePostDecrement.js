const write = text => process.stdout.write(String(text));

let calls = 0;
function good(n) {
  if (n === 0) return;
  write(n + " ");
  good(--n);
}
function bad(n) {
  calls++;
  if (n === 0 || calls > 5) return;
  write(n + " ");
  bad(n--); // passes the old value
}

good(5);
console.log();
bad(5);
console.log();
let a = 5;
const b = a--;
const c = --a;
console.log(`a=${a} b=${b} c=${c}`);
