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

function zigzag(root, flipEveryNode) {
  const result = [];
  if (!root) return result;
  const queue = [root];
  let reverse = false;
  while (queue.length) {
    const size = queue.length;
    const level = [];
    for (let i = 0; i < size; i++) {
      if (!reverse) {
        const n = queue.shift();
        level.push(n.val);
        if (n.left) queue.push(n.left);
        if (n.right) queue.push(n.right);
      } else {
        const n = queue.pop();
        level.push(n.val);
        if (n.right) queue.unshift(n.right);
        if (n.left) queue.unshift(n.left);
      }
      if (flipEveryNode) reverse = !reverse;
    }
    if (!flipEveryNode) reverse = !reverse;
    result.push(level);
  }
  return result;
}

const show = lists => JSON.stringify(lists).replaceAll(",", ", ");
const t = build(1, 2, 3, 4, 5, 6, 7);
console.log("per level: " + show(zigzag(t, false)));
console.log("per node:  " + show(zigzag(t, true)));
