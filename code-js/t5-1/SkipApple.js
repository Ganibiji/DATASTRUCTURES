function skipApple(up) {
  if (!up) return "";
  if (up.startsWith("apple")) return skipApple(up.slice(5));
  return up[0] + skipApple(up.slice(1));
}
function skipAppNotApple(up) {
  if (!up) return "";
  if (up.startsWith("app") && !up.startsWith("apple")) return skipAppNotApple(up.slice(3));
  return up[0] + skipAppNotApple(up.slice(1));
}

console.log(skipApple("bacapplecdah"));
console.log(skipApple("apple"));
console.log(skipAppNotApple("bcappdapplefg"));
console.log(skipAppNotApple("app"));
console.log(skipAppNotApple("apple"));
