// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

// every way of inserting ch into p
const insertions = (p, ch) => Array.from({ length: p.length + 1 }, (_, i) => p.slice(0, i) + ch + p.slice(i));

function permutations(p, up) {
  if (!up) {
    console.log(p);
    return;
  }
  for (const next of insertions(p, up[0])) permutations(next, up.slice(1));
}
function permutationsList(p, up) {
  if (!up) return [p];
  return insertions(p, up[0]).flatMap(next => permutationsList(next, up.slice(1)));
}
function permutationsCount(p, up) {
  if (!up) return 1;
  return insertions(p, up[0]).reduce((count, next) => count + permutationsCount(next, up.slice(1)), 0);
}

permutations("", "abc");
console.log(show(permutationsList("", "abc")));
console.log(permutationsCount("", "abcd"));
console.log(permutationsCount("", ""));
