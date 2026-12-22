// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function subseq(p, up) {
  if (!up) {
    console.log("[" + p + "]");
    return;
  }
  subseq(p + up[0], up.slice(1));
  subseq(p, up.slice(1));
}
function subseqAscii(p, up) {
  if (!up) {
    console.log(p);
    return;
  }
  subseqAscii(p + up[0], up.slice(1));
  subseqAscii(p, up.slice(1));
  subseqAscii(p + up.charCodeAt(0), up.slice(1));
}
function subseqAsciiRet(p, up) {
  if (!up) return [p];
  const rest = up.slice(1);
  return [
    ...subseqAsciiRet(p + up[0], rest),
    ...subseqAsciiRet(p, rest),
    ...subseqAsciiRet(p + up.charCodeAt(0), rest),
  ];
}
function subset(arr) {
  const outer = [[]];
  for (const num of arr) {
    const n = outer.length;
    for (let i = 0; i < n; i++) outer.push([...outer[i], num]);
  }
  return outer;
}
function subsetDuplicate(arr) {
  arr.sort((a, b) => a - b);
  const outer = [[]];
  let end = 0;
  for (let i = 0; i < arr.length; i++) {
    const start = i > 0 && arr[i] === arr[i - 1] ? end + 1 : 0;
    end = outer.length - 1;
    const n = outer.length;
    for (let j = start; j < n; j++) outer.push([...outer[j], arr[i]]);
  }
  return outer;
}

console.log("char + 0 = " + "a".charCodeAt(0));
subseq("", "abc");
console.log("--- with ASCII (ab) ---");
subseqAscii("", "ab");
console.log(show(subseqAsciiRet("", "ab")));
console.log("--- iterative subsets of {1,2,3} ---");
for (const list of subset([1, 2, 3])) console.log(show(list));
console.log("--- with duplicates {2,1,2} ---");
for (const list of subsetDuplicate([2, 1, 2])) console.log(show(list));
