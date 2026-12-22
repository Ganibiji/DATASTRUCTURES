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

const a = [3, 8, 7, 6, -2, -8, 4, 9];
const root = build(a, 0, a.length - 1);
console.log("total       = " + root.data);
console.log("sum [2,6]   = " + query(root, 2, 6));
update(root, 3, 14);
console.log("total after = " + root.data);
console.log("sum [2,6]   = " + query(root, 2, 6));
