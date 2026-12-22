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

function walk(n, pre, inOrder, post) {
  if (!n) return;
  pre.push(n.val);
  walk(n.left, pre, inOrder, post);
  inOrder.push(n.val);
  walk(n.right, pre, inOrder, post);
  post.push(n.val);
}

const pre = [], inOrder = [], post = [];
walk(build(10, 20, 12, 15, 13), pre, inOrder, post);
console.log("pre  " + show(pre));
console.log("in   " + show(inOrder));
console.log("post " + show(post));
