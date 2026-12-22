class TreeNode {
  constructor(val) {
    this.val = val;
    this.left = this.right = this.next = null;
  }
}

// builds a tree from level order, null = no child
function build(...v) {
  if (v.length === 0 || v[0] === null) return null;
  const root = new TreeNode(v[0]);
  const queue = [root];
  for (let i = 1; i < v.length; ) {
    const n = queue.shift();
    if (v[i] !== null) queue.push((n.left = new TreeNode(v[i])));
    i++;
    if (i < v.length && v[i] !== null) queue.push((n.right = new TreeNode(v[i])));
    i++;
  }
  return root;
}

function identical(a, b) {
  if (!a || !b) return a === b;
  return a.val === b.val && identical(a.left, b.left) && identical(a.right, b.right);
}
function balancedHeight(n) { // -1 = not balanced
  if (!n) return 0;
  const l = balancedHeight(n.left), r = balancedHeight(n.right);
  if (l < 0 || r < 0 || Math.abs(l - r) > 1) return -1;
  return Math.max(l, r) + 1;
}
function childrenSum(n) {
  if (!n || (!n.left && !n.right)) return true;
  const sum = (n.left?.val ?? 0) + (n.right?.val ?? 0);
  return n.val === sum && childrenSum(n.left) && childrenSum(n.right);
}
const gcd = (a, b) => (b === 0 ? a : gcd(b, a % b));
function maxSiblingGcd(n) {
  if (!n) return 0;
  const here = n.left && n.right ? gcd(n.left.val, n.right.val) : 0;
  return Math.max(here, maxSiblingGcd(n.left), maxSiblingGcd(n.right));
}
function kthLargest(root, k) {
  const stack = [];
  let n = root;
  while (n || stack.length) {
    for (; n; n = n.right) stack.push(n);
    n = stack.pop();
    if (--k === 0) return n.val;
    n = n.left;
  }
  throw new RangeError("k is larger than the tree");
}
function successor(root, key) {
  let best = null;
  while (root) {
    if (root.val > key) {
      best = root.val;
      root = root.left;
    } else {
      root = root.right;
    }
  }
  return best;
}

console.log(identical(build(1, 2, 3), build(1, 2, 3)));
console.log(balancedHeight(build(1, 2, null, 3)) >= 0);
console.log(childrenSum(build(10, 4, 6, 1, 3)));
console.log(maxSiblingGcd(build(1, 12, 18, 5, 10)));
const bst = build(5, 3, 7, 2, 4, 6, 8);
console.log(kthLargest(bst, 3));
console.log(successor(bst, 4));
