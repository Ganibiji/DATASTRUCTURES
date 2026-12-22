// JavaScript has no BigDecimal: keep a BigInt and the number of decimal places.
const decimal = text => {
  const [whole, fraction = ""] = text.split(".");
  return { n: BigInt(whole + fraction), scale: fraction.length };
};
const rescale = (d, scale) => d.n * 10n ** BigInt(scale - d.scale);
const add = (a, b) => {
  const scale = Math.max(a.scale, b.scale);
  return { n: rescale(a, scale) + rescale(b, scale), scale };
};
const negate = d => ({ n: -d.n, scale: d.scale });
const subtract = (a, b) => add(a, negate(b));
const multiply = (a, b) => ({ n: a.n * b.n, scale: a.scale + b.scale });
const text = ({ n, scale }) => {
  const digits = (n < 0n ? -n : n).toString().padStart(scale + 1, "0");
  const cut = digits.length - scale;
  return (n < 0n ? "-" : "") + digits.slice(0, cut) + (scale ? "." + digits.slice(cut) : "");
};

console.log("double:     " + (0.04 - 0.03));
console.log("BigDecimal: " + text(subtract(decimal("0.04"), decimal("0.03"))));
console.log("from double:" + (0.03).toFixed(55).replace(/0+$/, "")); // the exact value stored
const a = decimal("456576345675.4546376");
const b = decimal("547634565352.986785764");
console.log("add      " + text(add(b, a)));
console.log("subtract " + text(subtract(b, a)));
console.log("multiply " + text(multiply(b, a)));
console.log("negate   " + text(negate(b)));
const v = decimal("123.45");
console.log(`unscaled=${v.n} scale=${v.scale}`);
