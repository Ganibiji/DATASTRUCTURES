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

function find(n, x) {
  if (!n || n.val === x) return n;
  return find(n.left, x) ?? find(n.right, x);
}
function level(n, x, lev) {
  if (!n) return 0;
  if (n === x) return lev;
  return level(n.left, x, lev + 1) || level(n.right, x, lev + 1);
}
function siblings(n, x, y) {
  if (!n) return false;
  return (n.left === x && n.right === y) || (n.left === y && n.right === x)
    || siblings(n.left, x, y) || siblings(n.right, x, y);
}
function cousins(root, x, y) {
  const a = find(root, x), b = find(root, y);
  return level(root, a, 0) === level(root, b, 0) && !siblings(root, a, b);
}

console.log(cousins(build(1, 2, 3, 4), 4, 3));
console.log(cousins(build(1, 2, 3, null, 4, null, 5), 5, 4));
console.log(cousins(build(1, 2, 3, null, 4), 2, 3));
