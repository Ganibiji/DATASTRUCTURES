const write = text => process.stdout.write(String(text));

class Node {
  constructor(val) {
    this.val = val;
    this.next = null;
  }
}

class CircularList {
  head = null;
  tail = null;

  insert(val) {
    const node = new Node(val);
    if (!this.head) {
      this.head = this.tail = node.next = node;
      return;
    }
    this.tail.next = node;
    node.next = this.head;
    this.tail = node;
  }

  display() {
    let node = this.head;
    if (node) {
      do {
        write(node.val + " -> ");
        node = node.next;
      } while (node !== this.head);
    }
    console.log("HEAD");
  }

  delete(val) {
    let node = this.head;
    if (!node) return;
    if (this.head === this.tail && this.head.val === val) {
      this.head = this.tail = null;
      return;
    }
    if (node.val === val) {
      this.head = this.head.next;
      this.tail.next = this.head;
      return;
    }
    do {
      const n = node.next;
      if (n.val === val) {
        node.next = n.next;
        if (n === this.tail) this.tail = node;
        break;
      }
      node = node.next;
    } while (node !== this.head);
  }
}

const list = new CircularList();
for (const v of [23, 3, 19, 75]) list.insert(v);
list.display();
list.delete(19);
list.display();
list.delete(23);
list.display();
list.delete(75);
list.insert(8);
list.display();
list.delete(3);
list.delete(8);
list.display();
