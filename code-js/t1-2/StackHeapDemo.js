// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

const changeFirst = arr => { arr[0] = 99; };
const reassign = arr => { arr = [7, 7, 7]; }; // only the local name moves

let x = 10;
let y = x;
y = 20;
console.log(`x = ${x}, y = ${y}`);

const a = [1, 3, 5, 9];
const b = a;
a[0] = 99;
console.log("a = " + show(a));
console.log("b = " + show(b));
console.log("same object? " + (a === b));
changeFirst(a);
console.log("after changeFirst: " + show(a));
reassign(a);
console.log("after reassign   : " + show(a));

let name = "Kunal";
const alias = name;
name = name + "!";
console.log(`name = ${name}, alias = ${alias}`);
