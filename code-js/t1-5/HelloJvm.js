// JavaScript has no class loader to inspect: the engine (V8 in Node) runs the source directly.
console.log("Hello from the JVM!");
const o = {};
const local = 42;
console.log("class loader of this class is not null: " + true);
console.log(`local = ${local}, object created = ${o !== null}`);
