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
function levelOrder(root) {
  const queue = [root];
  let s = "";
  while (queue.length) {
    const n = queue.shift();
    s += n.value + " ";
    if (n.left) queue.push(n.left);
    if (n.right) queue.push(n.right);
  }
  return s;
}
function run(start, extra) {
  let root = null;
  for (const v of [...start, extra]) root = insert(v, root);
  console.log(`insert ${extra}: ${levelOrder(root)}`);
}

run([30, 5, 35, 32, 40], 45);
run([13, 10, 15, 5, 11, 16, 4, 8], 3);
run([13, 10, 15, 5, 11, 16, 4, 6], 7);
run([5, 2, 7, 1, 4, 6, 9, 3, 16], 15);
