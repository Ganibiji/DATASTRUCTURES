function build(arr, start, end) {
  const node = { start, end, data: 0, left: null, right: null };
  if (start === end) {
    node.data = arr[start];
    return node;
  }
  const mid = Math.floor((start + end) / 2);
  node.left = build(arr, start, mid);
  node.right = build(arr, mid + 1, end);
  node.data = node.left.data + node.right.data;
  return node;
}
function query(n, qs, qe) {
  if (n.start >= qs && n.end <= qe) return n.data;
  if (n.start > qe || n.end < qs) return 0;
  return query(n.left, qs, qe) + query(n.right, qs, qe);
}
function update(n, index, value) {
  if (index >= n.start && index <= n.end) {
    n.data = n.start === n.end ? value : update(n.left, index, value) + update(n.right, index, value);
  }
  return n.data;
}
function display(n) {
  console.log(`[${n.start}-${n.end}] ${n.data}`);
  if (n.left) display(n.left);
  if (n.right) display(n.right);
}

const arr = [3, 8, 6, 7, -2, -8, 4, 9];
const root = build(arr, 0, arr.length - 1);
display(root);
console.log("query(1,6) = " + query(root, 1, 6));
