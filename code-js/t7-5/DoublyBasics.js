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

  display() {
    let last = null;
    for (let node = this.head; node; node = node.next) {
      write(node.val + " -> ");
      last = node;
    }
    console.log("END");
    console.log("Print in reverse");
    for (; last; last = last.prev) write(last.val + " -> ");
    console.log();
  }
}

const list = new DoublyList();
for (const v of [3, 2, 8, 17]) list.insertFirst(v);
list.display();
