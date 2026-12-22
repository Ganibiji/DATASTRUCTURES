class Stack {
  ptr = -1;
  constructor(size) { this.data = new Int32Array(size); }
  isFull() { return this.ptr === this.data.length - 1; }
  push(item) {
    if (this.isFull()) return false;
    this.data[++this.ptr] = item;
    return true;
  }
  pop() { return this.data[this.ptr--]; }
}

class DynamicStack extends Stack {
  push(item) {
    if (this.isFull()) {
      const bigger = new Int32Array(this.data.length * 2);
      bigger.set(this.data);
      this.data = bigger;
    }
    return super.push(item);
  }
}

const s = new DynamicStack(5);
for (const x of [34, 45, 2, 9, 18, 89]) s.push(x);
console.log("capacity: " + s.data.length);
console.log("top     : " + s.pop());
