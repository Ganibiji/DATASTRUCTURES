const tree = [5, 6, 8, 9, null, 11];
for (let i = 0; i < tree.length; i++) {
  if (tree[i] === null) continue;
  const l = 2 * i + 1, r = 2 * i + 2;
  console.log(`index ${i} value ${tree[i]}  left=${tree[l] ?? null}  right=${tree[r] ?? null}`);
}
