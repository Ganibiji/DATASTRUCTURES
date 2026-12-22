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

function averages(root) {
  const result = [];
  let level = root ? [root] : [];
  while (level.length) {
    result.push(level.reduce((sum, n) => sum + n.val, 0) / level.length);
    level = level.flatMap(n => [n.left, n.right]).filter(Boolean);
  }
  return result;
}

// the node that follows key in level order
function successor(root, key) {
  const queue = root ? [root] : [];
  while (queue.length) {
    const n = queue.shift();
    if (n.left) queue.push(n.left);
    if (n.right) queue.push(n.right);
    if (n.val === key) break;
  }
  return queue[0] ?? null;
}

// Java prints 3.0 for a whole double
const asDouble = x => (Number.isInteger(x) ? x.toFixed(1) : String(x));
console.log("[" + averages(build(3, 9, 20, null, null, 15, 7)).map(asDouble).join(", ") + "]");
const t = build(3, 4, 8, 12, 14, 7, 11, null, null, 36, 9, null, null, 2, null,
  null, null, null, null, null, 44);
for (const key of [14, 11, 44]) {
  const s = successor(t, key);
  console.log(`successor of ${key} = ${s ? s.val : "none"}`);
}
