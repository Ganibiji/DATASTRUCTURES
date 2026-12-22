const write = text => process.stdout.write(String(text));

class Node {
  constructor(value, next) {
    this.value = value;
    this.next = next;
  }
}

function show(start) {
  for (let n = start; n; n = n.next) write(n.value + " -> ");
  console.log("END");
}

const head = new Node(3, new Node(5, new Node(1, new Node(9, null))));
show(head);
let node = head;
node = node.next;
node = node.next;
console.log(`node now at ${node.value}, head still at ${head.value}`);
show(head);
node.value = 77; // changes the list
show(head);
node = null; // only drops this reference
show(head);
let steps = 0;
for (let cur = head; cur; cur = cur.next) steps++;
console.log(`walked ${steps} nodes, head is still ${head.value}`);
