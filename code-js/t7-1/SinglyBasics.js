const write = text => process.stdout.write(String(text));

class Node {
  constructor(value, next = null) {
    this.value = value;
    this.next = next;
  }
}

class LinkedList {
  head = null;
  tail = null;
  size = 0;

  insertFirst(val) {
    this.head = new Node(val, this.head);
    this.tail ??= this.head;
    this.size++;
  }

  display() {
    for (let t = this.head; t; t = t.next) write(t.value + " -> ");
    console.log("END");
  }
}

const list = new LinkedList();
list.display();
for (const v of [3, 2, 8, 17]) list.insertFirst(v);
list.display();
console.log(`size = ${list.size}, head = ${list.head.value}, tail = ${list.tail.value}`);
