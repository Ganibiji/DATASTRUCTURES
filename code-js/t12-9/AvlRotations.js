class Node {
  constructor(value) {
    this.value = value;
    this.height = 0;
    this.left = this.right = null;
  }
}

const height = n => (n ? n.height : -1);
const fix = n => { n.height = Math.max(height(n.left), height(n.right)) + 1; };

function rightRotate(p) {
  const c = p.left;
  p.left = c.right;
  c.right = p;
  fix(p);
  fix(c);
  return c;
}
function leftRotate(c) {
  const p = c.right;
  c.right = p.left;
  p.left = c;
  fix(c);
  fix(p);
  return p;
}
function rotate(n) {
  if (height(n.left) - height(n.right) > 1) {
    if (height(n.left.left) < height(n.left.right)) n.left = leftRotate(n.left);
    return rightRotate(n);
  }
  if (height(n.right) - height(n.left) > 1) {
    if (height(n.right.right) < height(n.right.left)) n.right = rightRotate(n.right);
    return leftRotate(n);
  }
  return n;
}
function insert(v, n) {
  if (!n) return new Node(v);
  if (v < n.value) n.left = insert(v, n.left);
  if (v > n.value) n.right = insert(v, n.right);
  fix(n);
  return rotate(n);
}

const cases = [[30, 20, 10], [30, 10, 20], [10, 20, 30], [10, 30, 20]];
const names = ["left-left  ", "left-right ", "right-right", "right-left "];
cases.forEach((values, i) => {
  let root = null;
  for (const v of values) root = insert(v, root);
  console.log(`${names[i]} -> root=${root.value} left=${root.left.value} right=${root.right.value}`);
});
