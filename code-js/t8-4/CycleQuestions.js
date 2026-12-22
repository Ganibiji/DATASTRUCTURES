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

function meetingNode(head) {
  let fast = head, slow = head;
  while (fast && fast.next) {
    fast = fast.next.next;
    slow = slow.next;
    if (fast === slow) return slow;
  }
  return null;
}

function cycleLength(head) {
  const meet = meetingNode(head);
  if (!meet) return 0;
  let t = meet, len = 0;
  do { t = t.next; len++; } while (t !== meet);
  return len;
}

function cycleStart(head) {
  let len = cycleLength(head);
  if (len === 0) return null;
  let f = head, s = head;
  while (len-- > 0) s = s.next;
  while (f !== s) { f = f.next; s = s.next; }
  return s;
}

const head = of(1, 2, 3, 4, 5, 6, 7, 8);
console.log("cycle before linking: " + (meetingNode(head) !== null));
let four = head, last = head;
for (let i = 0; i < 3; i++) four = four.next;
while (last.next) last = last.next;
last.next = four;
console.log("cycle after linking : " + (meetingNode(head) !== null));
console.log("cycle length        : " + cycleLength(head));
console.log("cycle starts at     : " + cycleStart(head).val);
