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

function reverseBetween(head, left, right) {
  if (left === right) return head;
  let current = head, prev = null;
  for (let i = 0; current && i < left - 1; i++) {
    prev = current;
    current = current.next;
  }
  const last = prev, newEnd = current;
  for (let i = 0; current && i < right - left + 1; i++) {
    const next = current.next;
    current.next = prev;
    prev = current;
    current = next;
  }
  if (last) last.next = prev;
  else head = prev;
  newEnd.next = current;
  return head;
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

function isPalindrome(head) {
  let s = head, f = head;
  while (f && f.next) { s = s.next; f = f.next.next; }
  let second = reverse(s);
  const keep = second;
  while (head && second && head.val === second.val) {
    head = head.next;
    second = second.next;
  }
  const result = !head || !second;
  reverse(keep); // restore the list
  return result;
}

console.log(str(reverseBetween(of(1, 2, 3, 4, 5), 2, 4)));
const p = of(1, 2, 3, 2, 1);
console.log(isPalindrome(p) + "  restored: " + str(p));
console.log(isPalindrome(of(1, 2)));
