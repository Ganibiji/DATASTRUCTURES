let depth = 0;
const log = text => console.log("  ".repeat(depth) + text);

function print1(n) {
  depth++; log("enter print1, n=" + n);
  print2(2);
  log("exit  print1"); depth--;
}
function print2(n) {
  depth++; log("enter print2, n=" + n);
  print3(3);
  log("exit  print2"); depth--;
}
function print3(n) {
  depth++; log("enter print3, n=" + n);
  print4(4);
  log("exit  print3"); depth--;
}
function print4(n) {
  depth++; log("enter print4, n=" + n);
  print5(5);
  log("exit  print4"); depth--;
}
function print5(n) {
  depth++; log("enter print5, n=" + n);
  log("print5 finishes first");
  depth--;
}

console.log("main starts");
print1(1);
console.log("main ends, stack is empty again");
