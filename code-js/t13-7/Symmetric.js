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

function isSymmetric(root) {
  const queue = [root.left, root.right];
  while (queue.length) {
    const left = queue.shift(), right = queue.shift();
    if (!left && !right) continue;
    if (!left || !right || left.val !== right.val) return false;
    queue.push(left.left, right.right, left.right, right.left);
  }
  return true;
}

console.log(isSymmetric(build(1, 2, 2, 3, 4, 4, 3)));
console.log(isSymmetric(build(1, 2, 2, null, 3, null, 3)));
