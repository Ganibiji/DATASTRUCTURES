// prints an array the way Java prints a list
const show = a => "[" + a.join(", ") + "]";

// An array is JavaScript's stack, queue and deque.
const stack = [34, 45, 2, 9, 18];
console.log(`stack pop   : ${stack.pop()}, ${stack.pop()}`);

const queue = [3, 6, 5, 19, 1];
console.log(`queue remove: ${queue.shift()}, ${queue.shift()}`);

const deque = [];
deque.push(89);
deque.push(78);
deque.unshift(1);
const before = show(deque);
console.log(`deque       : ${before} removeFirst=${deque.shift()} removeLast=${deque.pop()}`);
