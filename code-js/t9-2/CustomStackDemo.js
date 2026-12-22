const write = text => process.stdout.write(String(text));

class Stack {
  #data;
  #ptr = -1;
  constructor(size) { this.#data = new Int32Array(size); }

  push(item) {
    if (this.#ptr === this.#data.length - 1) return false;
    this.#data[++this.#ptr] = item;
    return true;
  }

  pop() {
    if (this.#ptr === -1) throw new Error("Cannot pop from an empty stack");
    return this.#data[this.#ptr--];
  }

  peek() {
    if (this.#ptr === -1) throw new Error("Cannot peek into an empty stack");
    return this.#data[this.#ptr];
  }
}

const s = new Stack(5);
for (const x of [34, 45, 2, 9, 18]) s.push(x);
console.log("push on full: " + s.push(89));
console.log("peek        : " + s.peek());
for (let i = 0; i < 5; i++) write(s.pop() + " ");
console.log();
try {
  s.pop();
} catch (e) {
  console.log(e.message);
}
