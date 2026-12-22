const write = text => process.stdout.write(String(text));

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

function flatten(root) {
  for (let current = root; current; current = current.right) {
    if (current.left) {
      let last = current.left;
      while (last.right) last = last.right;
      last.right = current.right;
      current.right = current.left;
      current.left = null;
    }
  }
}

const root = build(1, 2, 5, 3, 4, null, 6);
flatten(root);
for (let n = root; n; n = n.right) write(n.val + " ");
console.log();
