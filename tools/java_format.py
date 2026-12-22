"""Small Java beautifier: one statement per line, 4-space indents. Only whitespace changes."""
import re

TOK = re.compile(r'(?P<com>//[^\n]*|/\*.*?\*/)|(?P<str>"(?:\\.|[^"\\\n])*"|\'(?:\\.|[^\'\\\n])+\')'
                 r'|(?P<nl>\n)|(?P<ws>[ \t]+)|(?P<p>[{}();])|(?P<o>[^\s{}();"\'/]+|/)', re.S)


def beautify(src):
    toks = [(m.lastgroup, m.group()) for m in TOK.finditer(src.replace("\r\n", "\n").expandtabs(4))]
    lines, cur = [], ""
    paren = 0
    braces = []          # (is_array_initialiser, paren depth outside, indent of the opening line)
    last = ""            # last significant token
    own = 0              # indent of the current source line, None once part of it has been emitted

    def flush():
        nonlocal cur, own
        text = cur.strip()
        if text:
            opened = [x[2] for x in braces if not x[0] and x[2] is not None]
            if own is None:
                level = opened[-1] + 4 if opened else 0
            else:
                level = own
            lines.append(" " * level + text)
            braces[:] = [(False, x[1], level) if x[2] is None and not x[0] else x for x in braces]
            own = None
        cur = ""

    def following(i):
        for kind, text in toks[i + 1:]:
            if kind not in ("ws", "nl"):
                return kind, text
        return "", ""

    def trailing_comment(i):
        for kind, text in toks[i + 1:]:
            if kind != "ws":
                return kind == "com"
        return False

    for i, (kind, text) in enumerate(toks):
        if kind == "nl":
            if not cur.strip() and i and toks[i - 1][0] == "nl" and lines and lines[-1]:
                lines.append("")
            flush()
            own = 0
            continue
        if kind == "ws":
            if not cur and own == 0 and (not i or toks[i - 1][0] == "nl"):
                own = len(text)
            if cur and not (cur.endswith("} ") and len(text) == 1):
                cur += text
            continue
        if kind == "com":
            if not cur.strip() and lines and last in (";", "{", "}") and i and toks[i - 1][0] != "nl" \
                    and not (i > 1 and toks[i - 2][0] == "nl"):
                lines[-1] += "  " + text      # keep a trailing comment with its statement
            else:
                cur += text
            continue
        if text == "(":
            paren += 1
            cur += text
        elif text == ")":
            paren -= 1
            cur += text
        elif text == "{":
            array = last.endswith(("=", "]", ",", "{", "(")) and (last != "{" or bool(braces and braces[-1][0]))
            braces.append((array, paren, None))
            if array:
                cur += text
            else:
                paren = 0
                if cur and not cur.endswith((" ", "(")):
                    cur += " "
                cur += "{"
                if following(i)[1] != "}" and not trailing_comment(i):
                    flush()
        elif text == "}":
            array, outer, level = braces.pop()
            if array:
                cur += text
            else:
                paren = outer
                if cur.strip() and not cur.rstrip().endswith("{"):
                    flush()
                if not cur.strip():
                    own = level or 0
                cur = cur.rstrip() + "}"
                nxt = following(i)[1]
                if nxt in ("else", "catch", "finally"):
                    cur = cur.rstrip() + " "
                elif nxt not in (";", ")", ",", ".") and not trailing_comment(i):
                    flush()
        elif text == ";":
            cur += text
            if paren == 0 and not trailing_comment(i):
                flush()
        else:
            if cur.startswith("}") and cur.endswith("}") and text not in ("else", "catch", "finally"):
                cur += " "
            cur += text
        # join "}" with a following else/catch written on the next line
        if text in ("else", "catch", "finally") and not cur.strip().startswith("}") and lines and lines[-1].strip() == "}":
            lines.pop()
            cur = "} " + cur.strip()
        last = text
    flush()
    return "\n".join(lines).strip("\n") + "\n"
