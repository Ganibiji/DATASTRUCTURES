const write = text => process.stdout.write(String(text));

class Node {
  constructor(val) {
    this.val = val;
    this.next = null;
    this.prev = null;
  }
}

class DoublyList {
  head = null;

  insertFirst(val) {
    const node = new Node(val);
    node.next = this.head;
    if (this.head) this.head.prev = node;
    this.head = node;
  }

  insertLast(val) {
    const node = new Node(val);
    if (!this.head) {
      this.head = node;
      return;
    }
    let last = this.head;
    while (last.next) last = last.next;
    last.next = node;
    node.prev = last;
  }

  find(value) {
    for (let node = this.head; node; node = node.next) {
      if (node.val === value) return node;
    }
    return null;
  }

  insert(after, val) {
    const p = this.find(after);
    if (!p) {
      console.log("does not exist");
      return;
    }
    const node = new Node(val);
    node.next = p.next;
    p.next = node;
    node.prev = p;
    if (node.next) node.next.prev = node;
  }

  display() {
    for (let node = this.head; node; node = node.next) write(node.val + " -> ");
    console.log("END");
  }
}

const list = new DoublyList();
for (const v of [3, 2, 8, 17]) list.insertFirst(v);
list.insertLast(99);
list.insert(8, 65);
list.display();
list.insert(99, 1);
list.insert(500, 4);
list.display();
const n = list.find(65);
console.log(`65 has prev ${n.prev.val} and next ${n.next.val}`);
