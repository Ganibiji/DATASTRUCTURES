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

function connect(root) { // needs a perfect tree
  if (!root) return null;
  for (let leftMost = root; leftMost.left; leftMost = leftMost.left) {
    for (let current = leftMost; current; current = current.next) {
      current.left.next = current.right;
      if (current.next) current.right.next = current.next.left;
    }
  }
  return root;
}

for (let start = connect(build(1, 2, 3, 4, 5, 6, 7)); start; start = start.left) {
  for (let n = start; n; n = n.next) write(n.val + " -> ");
  console.log("null");
}
