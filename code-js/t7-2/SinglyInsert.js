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

  insertLast(val) {
    if (!this.tail) return this.insertFirst(val);
    this.tail = this.tail.next = new Node(val);
    this.size++;
  }

  insert(val, index) {
    if (index === 0) return this.insertFirst(val);
    if (index === this.size) return this.insertLast(val);
    let temp = this.head;
    for (let i = 1; i < index; i++) temp = temp.next;
    temp.next = new Node(val, temp.next);
    this.size++;
  }

  display() {
    for (let t = this.head; t; t = t.next) write(t.value + " -> ");
    console.log("END");
  }
}

const list = new LinkedList();
for (const v of [3, 2, 8, 17]) list.insertFirst(v);
list.insertLast(99);
list.display();
list.insert(100, 3);
list.display();
list.insert(5, 0);
list.insert(6, list.size);
list.display();
console.log("size = " + list.size);
