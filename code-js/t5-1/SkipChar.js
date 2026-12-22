function skip(processed, unprocessed) {
  if (!unprocessed) {
    console.log(processed);
    return;
  }
  const ch = unprocessed[0];
  skip(ch === "a" ? processed : processed + ch, unprocessed.slice(1));
}
function skip2(unprocessed) {
  if (!unprocessed) return "";
  const ch = unprocessed[0];
  return (ch === "a" ? "" : ch) + skip2(unprocessed.slice(1));
}

skip("", "baccad");
console.log(skip2("baccad"));
console.log("[" + skip2("aaa") + "]  <- all characters skipped");
console.log("[" + skip2("") + "]  <- empty input");
console.log(skip2("xyz") + "  <- nothing to skip");
