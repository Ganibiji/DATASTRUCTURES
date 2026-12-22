class Node {
  constructor(value) {
    this.value = value;
    this.height = 0;
    this.left = this.right = null;
  }
}

const height = n => (n ? n.height : -1);
const fix = n => { n.height = Math.max(height(n.left), height(n.right)) + 1; };
const realHeight = n => (n ? 1 + Math.max(realHeight(n.left), realHeight(n.right)) : -1);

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

// The course's version: the + 1 is inside Math.max, so heights come out wrong.
function capturedLeftRotate(c) {
  const p = c.right;
  c.right = p.left;
  p.left = c;
  p.height = Math.max(height(p.left), height(p.right) + 1);
  c.height = Math.max(height(c.left), height(c.right) + 1);
  return p;
}
function capturedInsert(v, n) {
  if (!n) return new Node(v);
  n.right = capturedInsert(v, n.right);
  fix(n);
  if (height(n.right) - height(n.left) > 1) return capturedLeftRotate(n);
  return n;
}

let root = null;
for (let i = 0; i < 1000; i++) root = insert(i, root);
console.log(`corrected:       stored=${height(root)} real=${realHeight(root)}`);
const one = new Node(0);
one.right = new Node(1);
one.right.right = new Node(2);
fix(one.right);
fix(one);
const rotated = capturedLeftRotate(one);
console.log(`one captured rotation: stored=${rotated.height} real=${realHeight(rotated)}`);
let bad = null;
for (let i = 0; i < 1000; i++) bad = capturedInsert(i, bad);
console.log(`captured rotate: stored=${height(bad)} real=${realHeight(bad)}`);
