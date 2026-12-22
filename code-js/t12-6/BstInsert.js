class Node {
  constructor(value) {
    this.value = value;
    this.height = 0;
    this.left = this.right = null;
  }
}

const height = n => (n ? n.height : -1);

function insert(value, node) {
  if (!node) return new Node(value);
  if (value < node.value) node.left = insert(value, node.left);
  if (value > node.value) node.right = insert(value, node.right);
  node.height = Math.max(height(node.left), height(node.right)) + 1;
  return node;
}
function balanced(n) {
  if (!n) return true;
  return Math.abs(height(n.left) - height(n.right)) <= 1 && balanced(n.left) && balanced(n.right);
}
function display(n, details) {
  if (!n) return;
  console.log(details + n.value);
  display(n.left, `Left child of ${n.value} : `);
  display(n.right, `Right child of ${n.value} : `);
}

let root = null;
for (const v of [5, 2, 7, 1, 4, 6, 9, 8, 3, 10]) root = insert(v, root);
display(root, "Root Node: ");
console.log("balanced = " + balanced(root));
