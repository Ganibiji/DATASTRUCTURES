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

function serialize(node, list = []) {
  if (!node) {
    list.push("null");
    return list;
  }
  list.push(String(node.val));
  serialize(node.left, list);
  serialize(node.right, list);
  return list;
}
function deserialize(data) {
  const list = [...data].reverse();
  const rebuild = () => {
    const val = list.pop();
    if (val === "null") return null;
    const node = new TreeNode(Number(val));
    node.left = rebuild();
    node.right = rebuild();
    return node;
  };
  return rebuild();
}

const data = serialize(build(1, 2, 3, null, null, 4, 5));
console.log(show(data));
console.log(serialize(deserialize(data)).join() === data.join());
