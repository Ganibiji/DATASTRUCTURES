// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

function diceFace(p, target, face) {
  if (target === 0) {
    console.log(p);
    return;
  }
  for (let i = 1; i <= face && i <= target; i++) diceFace(p + i, target - i, face);
}
function diceFaceRet(p, target, face) {
  if (target === 0) return [p];
  const list = [];
  for (let i = 1; i <= face && i <= target; i++) list.push(...diceFaceRet(p + i, target - i, face));
  return list;
}

diceFace("", 4, 6);
console.log(show(diceFaceRet("", 4, 6)));
diceFace("", 4, 3);
console.log(show(diceFaceRet("", 4, 3)));
