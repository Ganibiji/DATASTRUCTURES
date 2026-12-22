// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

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

function invert(n) {
  if (!n) return null;
  [n.left, n.right] = [invert(n.right), invert(n.left)];
  return n;
}
function levels(root) {
  const out = [];
  const queue = [root];
  while (queue.length) {
    const n = queue.shift();
    out.push(n.val);
    if (n.left) queue.push(n.left);
    if (n.right) queue.push(n.right);
  }
  return out;
}

console.log(show(levels(invert(build(4, 2, 7, 1, 3, 6, 9)))));
