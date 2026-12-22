const arr = [2, 4, 6, 9, 11, 12, 14, 20, 36, 48];
for (const target of [36, 12, 5]) {
  console.log("target " + target);
  let s = 0, e = arr.length - 1, found = false;
  while (s <= e) {
    const m = s + Math.floor((e - s) / 2);
    console.log(`  s=${s} e=${e} m=${m} arr[m]=${arr[m]}`);
    if (arr[m] === target) {
      console.log("  found at index " + m);
      found = true;
      break;
    }
    if (target > arr[m]) s = m + 1;
    else e = m - 1;
  }
  if (!found) console.log("  s > e, not found");
}
