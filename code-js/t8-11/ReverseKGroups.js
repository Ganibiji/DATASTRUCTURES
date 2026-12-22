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

function hasK(n, k) {
  while (n && k > 0) { n = n.next; k--; }
  return k === 0;
}

function reverseGroups(head, k, alternate, full) {
  if (k <= 1 || !head) return head;
  let current = head, prev = null;
  while (current) {
    if (full && !hasK(current, k)) break;
    const last = prev, newEnd = current;
    for (let i = 0; current && i < k; i++) {
      const next = current.next;
      current.next = prev;
      prev = current;
      current = next;
    }
    if (last) last.next = prev;
    else head = prev;
    newEnd.next = current;
    prev = newEnd;
    if (alternate) {
      for (let i = 0; current && i < k; i++) {
        prev = current;
        current = current.next;
      }
    }
  }
  return head;
}

console.log("course, k=3    : " + str(reverseGroups(of(1, 2, 3, 4, 5, 6, 7, 8), 3, false, false)));
console.log("LeetCode 25    : " + str(reverseGroups(of(1, 2, 3, 4, 5, 6, 7, 8), 3, false, true)));
console.log("alternate, k=3 : " + str(reverseGroups(of(1, 2, 3, 4, 5, 6, 7, 8, 9), 3, true, false)));
