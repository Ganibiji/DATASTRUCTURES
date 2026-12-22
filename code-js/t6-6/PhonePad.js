// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

// 1 -> abc, 2 -> def, ...
const letters = digit => [0, 1, 2].map(k => String.fromCharCode(97 + (digit - 1) * 3 + k));

function pad(p, up) {
  if (!up) {
    console.log(p);
    return;
  }
  for (const ch of letters(Number(up[0]))) pad(p + ch, up.slice(1));
}
function padRet(p, up) {
  if (!up) return [p];
  return letters(Number(up[0])).flatMap(ch => padRet(p + ch, up.slice(1)));
}

const KEYS = ["", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"];
function letterCombinations(p, up) {
  if (!up) return p ? [p] : [];
  return [...KEYS[up[0]]].flatMap(ch => letterCombinations(p + ch, up.slice(1)));
}

pad("", "12");
console.log(show(padRet("", "12")));
console.log(show(letterCombinations("", "23")));
console.log(show(letterCombinations("", "7")));
console.log(show(letterCombinations("", "")));
