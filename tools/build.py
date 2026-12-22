#!/usr/bin/env python3
"""Build data/course-content.json + .js and source-coverage-report.html.

Inputs : data/src/*.json (chapter content), data/outline.json, data/screenshot-inventory.json,
         code/<topic>/*.java (added examples; compiled and run to capture real output)
Run    : python tools/build.py        (needs JDK on PATH only to refresh example outputs)
"""
import glob, html, json, os, shutil, subprocess, sys, tempfile

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
P = lambda *a: os.path.join(ROOT, *a)
load = lambda p: json.load(open(p, encoding="utf8"))

outline = load(P("data", "outline.json"))
inv = load(P("data", "screenshot-inventory.json"))
by_key = {e["file"].rsplit(".", 1)[0]: e for e in inv}
expected = {t["id"]: [s.rsplit(".", 1)[0] for s in t["screenshots"]] for c in outline["chapters"] for t in c["topics"]}

meta = load(P("data", "src", "_course.json"))
src = {}
for f in sorted(glob.glob(P("data", "src", "ch*.json"))):
    for t in load(f):
        src[t["id"]] = t

has_java = shutil.which("javac") and shutil.which("java")
errors = []


def run_java(path):
    name = os.path.splitext(os.path.basename(path))[0]
    with tempfile.TemporaryDirectory() as d:
        shutil.copy(path, d)
        r = subprocess.run(["javac", "-encoding", "UTF-8", os.path.basename(path)], cwd=d, capture_output=True, text=True)
        if r.returncode:
            errors.append(f"COMPILE {path}:\n{r.stderr}")
            return None
        r = subprocess.run(["java", "-Xss512k", name], cwd=d, capture_output=True, text=True, timeout=30)
        return (r.stdout + (("\n[stderr]\n" + r.stderr.strip()) if r.stderr.strip() else "")).rstrip("\n")


chapters = []
for ch in outline["chapters"]:
    topics = []
    for ot in ch["topics"]:
        t = dict(src.get(ot["id"], {}))
        if not t:
            if "--partial" not in sys.argv:
                errors.append(f"Topic {ot['id']} has no content")
            continue
        t["id"], t["title"] = ot["id"], t["title"] if "title" in t else ot["title"]
        # screenshots: compact [key, caption, explanation, {extras}]
        shots, seen = [], []
        for s in t.get("shots", []):
            key, cap, exp = s[0], s[1], s[2]
            extra = s[3] if len(s) > 3 else {}
            if key not in by_key:
                errors.append(f"{ot['id']}: unknown screenshot {key}")
                continue
            seen.append(key)
            shots.append(dict(f=by_key[key]["file"], cap=cap, exp=exp, **extra))
        if sorted(seen) != sorted(expected[ot["id"]]):
            missing = set(expected[ot["id"]]) - set(seen)
            extra = set(seen) - set(expected[ot["id"]])
            errors.append(f"{ot['id']}: screenshot mismatch missing={sorted(missing)} extra={sorted(extra)}")
        t["shots"] = shots
        # code files
        for c in t.get("code", []):
            if "file" in c:
                p = P("code", c["file"])
                c["code"] = open(p, encoding="utf8").read().rstrip("\n")
                if has_java:
                    out = run_java(p)
                    if out is not None:
                        c["output"] = out
                elif "output" not in c:
                    errors.append(f"{p}: no JDK, output unknown")
                c.setdefault("origin", "added")
        topics.append(t)
    if not topics:
        continue
    chapters.append(dict(id=ch["id"], title=ch["title"], blurb=ch.get("blurb", ""), topics=topics))

course = dict(meta, chapters=chapters)
if errors:
    print("BUILD ERRORS:\n" + "\n".join(errors))
    sys.exit(1)

os.makedirs(P("data"), exist_ok=True)
js = json.dumps(course, indent=1, ensure_ascii=False)
open(P("data", "course-content.json"), "w", encoding="utf8").write(js)
open(P("data", "course-content.js"), "w", encoding="utf8").write("window.COURSE = " + js + ";\n")

# ---------------- coverage report ----------------
tmap = {s["f"]: (t["id"], t["title"], s) for c in chapters for t in c["topics"] for s in t["shots"]}
docs = {}
for e in inv:
    docs.setdefault(e["doc"], []).append(e)
rows = ""
for e in inv:
    if e["file"] not in tmap:
        continue
    tid, ttl, s = tmap[e["file"]]
    flag = s.get("unclear", "")
    rows += f"<tr><td><a href='assets/screenshots/{e['file']}'>{e['file']}</a></td><td>{e['doc']}.docx #{e['seq']}</td><td><a href='index.html#/{tid}'>{html.escape(ttl)}</a></td><td>{html.escape(s['cap'])}</td><td>{'<b>Review:</b> ' + html.escape(flag) if flag else 'OK'}</td></tr>\n"
flagged = sum(1 for _, _, s in tmap.values() if s.get("unclear"))
code_n = sum(1 for c in chapters for t in c["topics"] for k in t.get("code", []) if k.get("origin") == "added")
docrows = "".join(f"<tr><td>{d}.docx</td><td>{len(v)}</td><td>Processed (images extracted in document order; typed captions kept)</td></tr>" for d, v in docs.items())
report = f"""<!DOCTYPE html><html lang="en"><head><meta charset="utf-8"><title>Source coverage report</title>
<link rel="stylesheet" href="css/styles.css"><style>body{{padding:30px 40px;max-width:1200px}}table{{border-collapse:collapse;width:100%;font-size:13px}}td,th{{border:1px solid #d9e2ec;padding:5px 8px;text-align:left;vertical-align:top}}th{{background:#f5f7fa}}</style></head><body>
<p><a href="index.html">&larr; Back to notes</a></p><h1>Source coverage report</h1>
<div class="callout ok"><b>{len(tmap)}</b> of <b>{len(inv)}</b> screenshots are placed in a topic. <b>{flagged}</b> carry a manual-review flag. <b>{code_n}</b> added Java examples were compiled and run during the build.</div>
<h2>Source documents</h2><table><tr><th>File</th><th>Images</th><th>Status</th></tr>{docrows}
<tr><td>~$CURSION.docx, ~$CURSION2.docx</td><td>0</td><td>Skipped: Word lock files, not content</td></tr></table>
<h2>Not processed / gaps</h2><ul>
<li>No text-only (.txt/.rtf) notes were found; all content is in the .docx files.</li>
<li>The documents were still being edited while this report was generated. Re-run the import (see README) after adding more screenshots.</li>
<li>No OCR engine was available; text in screenshots was read visually, so transcriptions of handwriting are marked where uncertain.</li></ul>
<h2>Every screenshot</h2><table><tr><th>File</th><th>Source</th><th>Topic</th><th>Caption</th><th>Status</th></tr>{rows}</table></body></html>"""
open(P("source-coverage-report.html"), "w", encoding="utf8").write(report)
print(f"OK: {sum(len(c['topics']) for c in chapters)} topics, {len(inv)} screenshots, {code_n} added examples, {flagged} flagged")
