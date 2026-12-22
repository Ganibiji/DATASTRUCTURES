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

function sumNumbers(node, sum = 0) {
  if (!node) return 0;
  sum = sum * 10 + node.val;
  if (!node.left && !node.right) return sum;
  return sumNumbers(node.left, sum) + sumNumbers(node.right, sum);
}

console.log(sumNumbers(build(1, 2, 3)));
console.log(sumNumbers(build(4, 9, 0, 5, 1)));
