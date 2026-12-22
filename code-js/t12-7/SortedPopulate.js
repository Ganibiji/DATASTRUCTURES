class Node {
  constructor(value) {
    this.value = value;
    this.height = 0;
    this.left = this.right = null;
  }
}

const height = n => (n ? n.height : -1);

class Tree {
  root = null;
  insert(value, node = this.root) {
    const add = n => {
      if (!n) return new Node(value);
      if (value < n.value) n.left = add(n.left);
      if (value > n.value) n.right = add(n.right);
      n.height = Math.max(height(n.left), height(n.right)) + 1;
      return n;
    };
    this.root = add(this.root);
  }
  balanced(n = this.root) {
    if (!n) return true;
    return Math.abs(height(n.left) - height(n.right)) <= 1 && this.balanced(n.left) && this.balanced(n.right);
  }
  populateSorted(nums, start, end) { // end is excluded
    if (start >= end) return;
    const mid = Math.floor((start + end) / 2);
    this.insert(nums[mid]);
    this.populateSorted(nums, start, mid);
    this.populateSorted(nums, mid + 1, end);
  }
}

const nums = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
const plain = new Tree();
for (const v of nums) plain.insert(v);
console.log(`one by one:     height=${plain.root.height} root=${plain.root.value}`);
const mid = new Tree();
mid.populateSorted(nums, 0, nums.length);
console.log(`middle first:   height=${mid.root.height} root=${mid.root.value} balanced=${mid.balanced()}`);
