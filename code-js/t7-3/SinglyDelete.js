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
    const temp = this.get(index - 1);
    temp.next = new Node(val, temp.next);
    this.size++;
  }

  get(index) {
    let node = this.head;
    for (let i = 0; i < index; i++) node = node.next;
    return node;
  }

  find(value) {
    for (let node = this.head; node; node = node.next) {
      if (node.value === value) return node;
    }
    return null;
  }

  deleteFirst() {
    const val = this.head.value;
    this.head = this.head.next;
    if (!this.head) this.tail = null;
    this.size--;
    return val;
  }

  deleteLast() {
    if (this.size <= 1) return this.deleteFirst();
    const val = this.tail.value;
    this.tail = this.get(this.size - 2);
    this.tail.next = null;
    this.size--;
    return val;
  }

  delete(index) {
    if (index === 0) return this.deleteFirst();
    if (index === this.size - 1) return this.deleteLast();
    const prev = this.get(index - 1);
    const val = prev.next.value;
    prev.next = prev.next.next;
    this.size--;
    return val;
  }

  display() {
    for (let t = this.head; t; t = t.next) write(t.value + " -> ");
    console.log("END");
  }
}

const list = new LinkedList();
for (const v of [3, 2, 8, 17]) list.insertFirst(v);
list.insertLast(99);
list.insert(100, 3);
list.display();
console.log(list.deleteFirst());
list.display();
console.log(list.deleteLast());
list.display();
console.log(list.delete(2));
list.display();
console.log("size = " + list.size);
console.log(`find(2) found: ${list.find(2) !== null}, find(42) found: ${list.find(42) !== null}`);
