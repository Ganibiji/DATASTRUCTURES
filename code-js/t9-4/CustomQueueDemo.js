const write = text => process.stdout.write(String(text));

class Queue {
  #data;
  #end = 0;
  constructor(size) { this.#data = new Int32Array(size); }

  insert(item) {
    if (this.#end === this.#data.length) return false;
    this.#data[this.#end++] = item;
    return true;
  }

  remove() {
    if (this.#end === 0) throw new Error("Queue is empty");
    const removed = this.#data[0];
    for (let i = 1; i < this.#end; i++) this.#data[i - 1] = this.#data[i];
    this.#end--;
    return removed;
  }

  display() {
    for (let i = 0; i < this.#end; i++) write(this.#data[i] + " ");
    console.log("END");
  }
}

const q = new Queue(5);
for (const x of [3, 6, 5, 19, 1]) q.insert(x);
q.display();
console.log(q.remove());
q.display();
