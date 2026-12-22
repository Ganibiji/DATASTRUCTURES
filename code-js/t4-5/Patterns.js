const write = text => process.stdout.write(String(text));

function triangle(r, c) {
  if (r === 0) return;
  if (c < r) {
    write("*");
    triangle(r, c + 1);
  } else {
    console.log();
    triangle(r - 1, 0);
  }
}
function triangle2(r, c) {
  if (r === 0) return;
  if (c < r) {
    triangle2(r, c + 1);
    write("*");
  } else {
    triangle2(r - 1, 0);
    if (r > 1) console.log();
  }
}

triangle(4, 0);
console.log("-----");
triangle2(4, 0);
console.log();
console.log("-----");
triangle(0, 0);
console.log("(r = 0 prints nothing)");
