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

class List {
  head = null;
  tail = null;
  size = 0;

  add(v) {
    const n = new Node(v);
    if (!this.head) this.head = n;
    else this.tail.next = n;
    this.tail = n;
    this.size++;
  }

  get(i) {
    let n = this.head;
    while (i-- > 0) n = n.next;
    return n;
  }

  bubbleSort(row = this.size - 1, col = 0) {
    if (row <= 0) return;
    if (col >= row) return this.bubbleSort(row - 1, 0);
    const first = this.get(col), second = this.get(col + 1);
    if (first.val > second.val) {
      if (first === this.head) this.head = second;
      else this.get(col - 1).next = second;
      first.next = second.next;
      second.next = first;
      if (second === this.tail) this.tail = first;
    }
    this.bubbleSort(row, col + 1);
  }
}

const list = new List();
for (let i = 7; i > 0; i--) list.add(i);
console.log(str(list.head));
list.bubbleSort();
console.log(str(list.head) + "   tail=" + list.tail.val);
const two = new List();
two.add(2);
two.add(1);
two.bubbleSort();
console.log(str(two.head) + "   tail=" + two.tail.val);
