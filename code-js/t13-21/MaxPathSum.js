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

function maxPathSum(root) {
  let ans = -Infinity;
  const gain = node => {
    if (!node) return 0;
    const left = Math.max(0, gain(node.left));
    const right = Math.max(0, gain(node.right));
    ans = Math.max(ans, left + right + node.val);
    return Math.max(left, right) + node.val;
  };
  gain(root);
  return ans;
}

console.log(maxPathSum(build(1, 2, 3)));
console.log(maxPathSum(build(-10, 9, 20, null, null, 15, 7)));
console.log(maxPathSum(build(-3)));
