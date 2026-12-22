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

function findPaths(root, sum) {
  const paths = [], path = [];
  const walk = (node, left) => {
    if (!node) return;
    path.push(node.val);
    if (node.val === left && !node.left && !node.right) {
      paths.push([...path]);
    } else {
      walk(node.left, left - node.val);
      walk(node.right, left - node.val);
    }
    path.pop();
  };
  walk(root, sum);
  return paths;
}

const root = build(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1);
console.log(JSON.stringify(findPaths(root, 22)).replaceAll(",", ", "));
