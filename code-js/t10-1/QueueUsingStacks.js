class CostlyAdd {
  #first = [];
  #second = [];
  add(item) {
    while (this.#first.length) this.#second.push(this.#first.pop());
    this.#first.push(item);
    while (this.#second.length) this.#first.push(this.#second.pop());
  }
  remove() { return this.#first.pop(); }
  peek() { return this.#first.at(-1); }
}

class Amortized {
  #in = [];
  #out = [];
  add(item) { this.#in.push(item); }
  remove() { this.#move(); return this.#out.pop(); }
  peek() { this.#move(); return this.#out.at(-1); }
  #move() {
    if (!this.#out.length) while (this.#in.length) this.#out.push(this.#in.pop());
  }
}

const a = new CostlyAdd();
const b = new Amortized();
for (let i = 1; i <= 5; i++) {
  a.add(i);
  b.add(i);
}
console.log(`costly add : ${a.remove()} ${a.remove()} peek=${a.peek()}`);
console.log(`amortized  : ${b.remove()} ${b.remove()} peek=${b.peek()}`);
