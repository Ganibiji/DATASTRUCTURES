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

function insertRec(node, val, index) {
  if (index === 0) return new Node(val, node);
  if (!node) throw new RangeError("index past the end");
  node.next = insertRec(node.next, val, index - 1);
  return node;
}

let head = of(3, 5, 9, 1);
head = insertRec(head, 7, 3);
console.log(str(head));
head = insertRec(head, 100, 0);
console.log(str(head));
