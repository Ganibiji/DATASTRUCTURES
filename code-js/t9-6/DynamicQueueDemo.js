class CircularQueue {
  front = 0;
  end = 0;
  size = 0;
  constructor(cap) { this.data = new Int32Array(cap); }

  isFull() { return this.size === this.data.length; }

  insert(item) {
    if (this.isFull()) return false;
    this.data[this.end] = item;
    this.end = (this.end + 1) % this.data.length;
    this.size++;
    return true;
  }

  remove() {
    if (this.size === 0) throw new Error("Queue is empty");
    const removed = this.data[this.front];
    this.front = (this.front + 1) % this.data.length;
    this.size--;
    return removed;
  }

  display() {
    let s = "";
    for (let k = 0; k < this.size; k++) s += this.data[(this.front + k) % this.data.length] + " -> ";
    console.log(s + "END");
  }
}

class DynamicQueue extends CircularQueue {
  insert(item) {
    if (this.isFull()) {
      const temp = new Int32Array(this.data.length * 2);
      for (let i = 0; i < this.data.length; i++) temp[i] = this.data[(this.front + i) % this.data.length];
      this.front = 0;
      this.end = this.data.length;
      this.data = temp;
    }
    return super.insert(item);
  }
}

const q = new DynamicQueue(5);
for (const x of [3, 6, 5, 19, 1]) q.insert(x);
q.remove();
q.insert(133);
q.insert(7);
q.display();
console.log(`capacity=${q.data.length} front=${q.front} end=${q.end}`);
