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

function deleteDuplicates(head) {
  let node = head;
  while (node && node.next) {
    if (node.val === node.next.val) node.next = node.next.next;
    else node = node.next;
  }
  return head;
}

console.log(str(deleteDuplicates(of(1, 1, 2, 3, 3, 3))));
console.log(str(deleteDuplicates(of())));
