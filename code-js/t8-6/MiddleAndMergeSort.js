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

function middle(head) {
  let s = head, f = head;
  while (f && f.next) { s = s.next; f = f.next.next; }
  return s;
}

// cut the list in two and return the second half
function split(head) {
  let midPrev = null;
  while (head && head.next) {
    midPrev = midPrev === null ? head : midPrev.next;
    head = head.next.next;
  }
  const mid = midPrev.next;
  midPrev.next = null;
  return mid;
}

function merge(a, b) {
  const dummy = new Node(0);
  let tail = dummy;
  while (a && b) {
    if (a.val < b.val) { tail.next = a; a = a.next; }
    else { tail.next = b; b = b.next; }
    tail = tail.next;
  }
  tail.next = a ?? b;
  return dummy.next;
}

function sortList(head) {
  if (!head || !head.next) return head;
  const mid = split(head);
  return merge(sortList(head), sortList(mid));
}

console.log("middle of 1..5 : " + str(middle(of(1, 2, 3, 4, 5))));
console.log("middle of 1..6 : " + str(middle(of(1, 2, 3, 4, 5, 6))));
console.log("sorted         : " + str(sortList(of(4, 2, 1, 5, 3))));
