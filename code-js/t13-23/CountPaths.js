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

// paths that end at the last node of "path" and add up to sum
function endingHere(path, sum) {
  let count = 0, s = 0;
  for (let i = path.length - 1; i >= 0; i--) {
    s += path[i];
    if (s === sum) count++;
  }
  return [count, s];
}
function countPaths(node, sum, path = []) {
  if (!node) return 0;
  path.push(node.val);
  let [count] = endingHere(path, sum);
  count += countPaths(node.left, sum, path) + countPaths(node.right, sum, path);
  path.pop();
  return count;
}
// The course's version: it passes the running total to the left child instead of sum.
function asCaptured(node, sum, path = []) {
  if (!node) return 0;
  path.push(node.val);
  let [count, s] = endingHere(path, sum);
  count += asCaptured(node.left, s, path) + asCaptured(node.right, sum, path);
  path.pop();
  return count;
}

const root = build(1, 3, 2, null, null, 1, 3, 11, null, 2, null, null, null, null, 2, 16);
console.log("fixed:       " + countPaths(root, 3));
console.log("as captured: " + asCaptured(root, 3));
