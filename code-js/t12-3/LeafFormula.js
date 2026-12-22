class Node {
  constructor(left = null, right = null) {
    this.left = left;
    this.right = right;
  }
}

let leaves = 0, two = 0;
function count(n) {
  if (!n) return;
  if (!n.left && !n.right) leaves++;
  if (n.left && n.right) two++;
  count(n.left);
  count(n.right);
}

const x = new Node();
count(new Node(x, x));
console.log(`leaves=${leaves} two-child nodes (root included)=${two}`);
console.log("formula without the root would give " + (1 + two - 1));
for (let h = 0; h <= 3; h++) {
  console.log(`perfect tree h=${h}: nodes=${(1 << (h + 1)) - 1} leaves=${1 << h} internal=${(1 << h) - 1}`);
}
