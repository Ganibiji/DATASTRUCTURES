class Node {
  constructor(value, left = null, right = null) {
    this.value = value;
    this.left = left;
    this.right = right;
  }
}

let out = "";
function pre(n) { if (!n) return; out += n.value + " "; pre(n.left); pre(n.right); }
function inOrder(n) { if (!n) return; inOrder(n.left); out += n.value + " "; inOrder(n.right); }
function post(n) { if (!n) return; post(n.left); post(n.right); out += n.value + " "; }
function capturedPost(n) { if (!n) return; pre(n.left); pre(n.right); out += n.value + " "; }
function show(name) { console.log(name + out); out = ""; }

const root = new Node(10,
  new Node(20, new Node(15), new Node(13)),
  new Node(12));
pre(root); show("pre-order:     ");
inOrder(root); show("in-order:      ");
post(root); show("post-order:    ");
capturedPost(root); show("captured post: ");
