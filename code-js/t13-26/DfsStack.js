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

function dfsStack(node) {
  const order = [];
  const stack = node ? [node] : [];
  while (stack.length) {
    const removed = stack.pop();
    order.push(removed.val);
    if (removed.right) stack.push(removed.right);
    if (removed.left) stack.push(removed.left);
  }
  return order;
}

console.log(show(dfsStack(build(12, 3, 9, 5, 6, 18, null, null, null, 4))));
