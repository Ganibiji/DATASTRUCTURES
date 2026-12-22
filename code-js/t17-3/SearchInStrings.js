function search(str, target) {
  for (let i = 0; i < str.length; i++) {
    if (target === str[i]) return true;
  }
  return false;
}
function search2(str, target) {
  for (const ch of str) {
    if (ch === target) return true;
  }
  return false;
}

const name = "Kunal";
console.log(search(name, "u"));
console.log(search2(name, "z"));
console.log(search("", "a"));
