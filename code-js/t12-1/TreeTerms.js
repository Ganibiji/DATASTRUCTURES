class Node {
  constructor(value, left = null, right = null) {
    this.value = value;
    this.left = left;
    this.right = right;
  }
}

const size = n => (n ? 1 + size(n.left) + size(n.right) : 0);
const height = n => (n ? 1 + Math.max(height(n.left), height(n.right)) : -1);
function leaves(n) {
  if (!n) return 0;
  if (!n.left && !n.right) return 1;
  return leaves(n.left) + leaves(n.right);
}
const leaf = v => new Node(v);

const nine = new Node(9, leaf(3), leaf(4));
const root = new Node(5, new Node(6, leaf(14)), new Node(8, nine, leaf(11)));
console.log("size   = " + size(root));
console.log("height = " + height(root));
console.log("leaves = " + leaves(root));
