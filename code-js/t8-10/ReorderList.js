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

function reverse(head) {
  let prev = null;
  while (head) {
    const next = head.next;
    head.next = prev;
    prev = head;
    head = next;
  }
  return prev;
}

function reorder(head) {
  if (!head || !head.next) return;
  let s = head, f = head;
  while (f && f.next) { s = s.next; f = f.next.next; }
  let hs = reverse(s), hf = head;
  while (hf && hs) {
    let temp = hf.next;
    hf.next = hs;
    hf = temp;
    temp = hs.next;
    hs.next = hf;
    hs = temp;
  }
  if (hf) hf.next = null;
}

const a = of(1, 2, 3, 4, 5, 6, 7);
reorder(a);
console.log(str(a));
const b = of(1, 2, 3, 4);
reorder(b);
console.log(str(b));
