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

function kthSmallest(root, k) {
  let count = 0;
  const find = n => {
    if (!n) return null;
    const left = find(n.left);
    if (left) return left;
    if (++count === k) return n;
    return find(n.right);
  };
  return find(root).val;
}

console.log(kthSmallest(build(5, 3, 6, 2, 4, null, null, 1), 3));
console.log(kthSmallest(build(3, 1, 4, null, 2), 1));
