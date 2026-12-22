const write = text => process.stdout.write(String(text));

class Node {
  constructor(value) {
    this.value = value;
    this.left = this.right = null;
  }
}

// reads the input one word at a time, like Java's Scanner
const words = "15 true 6 true 8 false true 10 false false true 14 false false true 9 false false".split(" ");
const nextInt = () => Number(words.shift());
const nextBoolean = () => words.shift() === "true";

function populate(node) {
  if (nextBoolean()) {
    node.left = new Node(nextInt());
    populate(node.left);
  }
  if (nextBoolean()) {
    node.right = new Node(nextInt());
    populate(node.right);
  }
}
function display(n, indent) {
  if (!n) return;
  console.log(indent + n.value);
  display(n.left, indent + "    ");
  display(n.right, indent + "    ");
}
function prettyDisplay(n, level) {
  if (!n) return;
  prettyDisplay(n.right, level + 1);
  if (level !== 0) {
    write("|       ".repeat(level - 1));
    console.log("|------>" + n.value);
  } else {
    console.log(n.value);
  }
  prettyDisplay(n.left, level + 1);
}

const root = new Node(nextInt());
populate(root);
display(root, "");
console.log();
prettyDisplay(root, 0);
