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

function findPath(node, arr, index = 0) {
  if (!node || index >= arr.length || node.val !== arr[index]) return false;
  if (!node.left && !node.right && index === arr.length - 1) return true;
  return findPath(node.left, arr, index + 1) || findPath(node.right, arr, index + 1);
}

const root = build(3, 5, 9, null, null, 10, 12, 16, null, 8);
console.log(findPath(root, [3, 9, 12, 8]));
console.log(findPath(root, [3, 9, 12]));
