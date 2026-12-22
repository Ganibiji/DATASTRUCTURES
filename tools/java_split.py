"""Split a Java example into (core code, main method)."""
import re

MAIN = re.compile(r'^[ \t]*(?:public\s+)?static\s+void\s+main\s*\(', re.M)
# strings, chars and comments are skipped so their braces are not counted
TOKEN = re.compile(r'"(?:\\.|[^"\\\n])*"|\'(?:\\.|[^\'\\\n])+\'|//[^\n]*|/\*.*?\*/|[{}]', re.S)


def split_main(src):
    src = src.replace('\r\n', '\n')
    m = MAIN.search(src)
    if not m:
        return src, ''
    depth = 0
    for t in TOKEN.finditer(src, m.end()):
        if t.group() == '{':
            depth += 1
        elif t.group() == '}':
            depth -= 1
            if depth == 0:
                return src[:m.start()] + src[t.end():].lstrip('\n'), src[m.start():t.end()]
    return src, ''
