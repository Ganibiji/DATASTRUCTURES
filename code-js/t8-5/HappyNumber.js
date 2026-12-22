function square(n) {
  let ans = 0;
  for (; n > 0; n = Math.trunc(n / 10)) ans += (n % 10) ** 2;
  return ans;
}

function isHappy(n) {
  let slow = n, fast = n;
  do {
    slow = square(slow);
    fast = square(square(fast));
  } while (slow !== fast);
  return slow === 1;
}

let path = "12:";
for (let i = 0, n = 12; i < 13; i++) {
  n = square(n);
  path += " " + n;
}
console.log(path);
console.log("isHappy(12) = " + isHappy(12));
console.log("isHappy(19) = " + isHappy(19));
