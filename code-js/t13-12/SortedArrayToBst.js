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

function toBst(a, lo, hi) {
  if (lo > hi) return null;
  const mid = lo + Math.floor((hi - lo) / 2);
  const node = new TreeNode(a[mid]);
  node.left = toBst(a, lo, mid - 1);
  node.right = toBst(a, mid + 1, hi);
  return node;
}
function print(n, indent) {
  if (!n) return;
  console.log(indent + n.val);
  print(n.left, indent + "    ");
  print(n.right, indent + "    ");
}

const nums = [-10, -3, 0, 5, 9];
print(toBst(nums, 0, nums.length - 1), "");
