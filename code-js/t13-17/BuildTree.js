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

function buildTree(preorder, inorder) {
  if (!preorder.length) return null;
  const node = new TreeNode(preorder[0]);
  const index = inorder.indexOf(preorder[0]);
  node.left = buildTree(preorder.slice(1, index + 1), inorder.slice(0, index));
  node.right = buildTree(preorder.slice(index + 1), inorder.slice(index + 1));
  return node;
}
function preOrder(n, out = []) {
  if (!n) return out;
  out.push(n.val);
  preOrder(n.left, out);
  preOrder(n.right, out);
  return out;
}
function inOrder(n, out = []) {
  if (!n) return out;
  inOrder(n.left, out);
  out.push(n.val);
  inOrder(n.right, out);
  return out;
}

const root = buildTree([3, 9, 20, 15, 7], [9, 3, 15, 20, 7]);
console.log("pre-order: " + show(preOrder(root)));
console.log("in-order:  " + show(inOrder(root)));
