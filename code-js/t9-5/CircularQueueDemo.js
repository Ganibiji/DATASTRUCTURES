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

const q = new CircularQueue(5);
for (const x of [3, 6, 5, 19, 1]) q.insert(x);
q.display();
console.log("removed " + q.remove());
q.insert(133);
q.display();
console.log(`front=${q.front} end=${q.end} full=${q.isFull()}`);
