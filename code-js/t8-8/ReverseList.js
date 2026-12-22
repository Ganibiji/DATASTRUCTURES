class Node {
  constructor(val, next = null) {
    this.val = val;
    this.next = next;
  }
}

const of = (...values) => values.reduceRight((next, v) => new Node(v, next), null);

function str(n) {
  let s = "";
  for (; n; n = n.next) s += n.val + " -> ";
  return s + "END";
}

function reverseIterative(head) {
  let prev = null;
  while (head) [head.next, prev, head] = [prev, head, head.next];
  return prev;
}

function reverseRecursive(node) {
  if (!node || !node.next) return node;
  const newHead = reverseRecursive(node.next);
  node.next.next = node;
  node.next = null;
  return newHead;
}

console.log(str(reverseIterative(of(5, 4, 3, 2, 1))));
console.log(str(reverseRecursive(of(5, 4, 3, 2, 1))));
console.log(str(reverseIterative(of())));
