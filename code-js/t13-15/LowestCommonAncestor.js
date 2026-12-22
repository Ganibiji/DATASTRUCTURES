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

function lca(root, p, q) {
  if (!root || root.val === p || root.val === q) return root;
  const left = lca(root.left, p, q);
  const right = lca(root.right, p, q);
  if (left && right) return root;
  return left ?? right;
}

const t = build(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
console.log(lca(t, 5, 1).val);
console.log(lca(t, 5, 4).val);
console.log(lca(t, 7, 8).val);
