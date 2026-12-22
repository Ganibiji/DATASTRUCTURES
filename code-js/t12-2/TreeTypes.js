class Node {
  constructor(left = null, right = null) {
    this.left = left;
    this.right = right;
  }
}

const size = n => (n ? 1 + size(n.left) + size(n.right) : 0);
const height = n => (n ? 1 + Math.max(height(n.left), height(n.right)) : -1);
function full(n) {
  if (!n) return true;
  if (!n.left !== !n.right) return false;
  return full(n.left) && full(n.right);
}
const perfect = n => size(n) === (1 << (height(n) + 1)) - 1;
function complete(n, index, total) {
  if (!n) return true;
  if (index >= total) return false;
  return complete(n.left, 2 * index + 1, total) && complete(n.right, 2 * index + 2, total);
}
function report(name, n) {
  console.log(`${name}: full=${full(n)} complete=${complete(n, 0, size(n))} perfect=${perfect(n)}`);
}

const x = new Node();
report("three nodes   ", new Node(x, x));
report("left child only", new Node(x, null));
report("skewed chain  ", new Node(null, new Node(null, x)));
