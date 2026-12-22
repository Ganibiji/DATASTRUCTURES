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

function rotateRight(head, k) {
  if (k <= 0 || !head || !head.next) return head;
  let last = head, length = 1;
  while (last.next) { last = last.next; length++; }
  last.next = head; // close the ring
  let newLast = head;
  for (let i = 0; i < length - (k % length) - 1; i++) newLast = newLast.next;
  head = newLast.next;
  newLast.next = null;
  return head;
}

console.log(str(rotateRight(of(1, 2, 3, 4, 5), 2)));
console.log(str(rotateRight(of(1, 2, 3, 4, 5, 6), 3)));
console.log(str(rotateRight(of(0, 1, 2), 4)));
console.log(str(rotateRight(of(1, 2, 3), 3)));
