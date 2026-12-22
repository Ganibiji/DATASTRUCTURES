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

function levelOrder(root) {
  const result = [];
  let level = root ? [root] : [];
  while (level.length) {
    result.push(level.map(n => n.val));
    level = level.flatMap(n => [n.left, n.right]).filter(Boolean);
  }
  return result;
}

console.log(JSON.stringify(levelOrder(build(3, 9, 20, null, null, 15, 7))).replaceAll(",", ", "));
console.log(JSON.stringify(levelOrder(build(1, 2, 3, 4, 5, 6, 7, 8, 9, null, null, 10, null, null, 11))).replaceAll(",", ", "));
