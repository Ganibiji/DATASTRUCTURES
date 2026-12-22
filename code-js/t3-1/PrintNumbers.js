const write = text => process.stdout.write(String(text));

function fun(n) {
  if (n === 0) return;
  write(n + " ");
  fun(n - 1);
}
function funRev(n) {
  if (n === 0) return;
  funRev(n - 1);
  write(n + " ");
}
function funBoth(n) {
  if (n === 0) return;
  write(n + " ");
  funBoth(n - 1);
  write(n + " ");
}

fun(5); console.log();
funRev(5); console.log();
funBoth(5); console.log();
fun(0); console.log("(nothing printed for 0)");
