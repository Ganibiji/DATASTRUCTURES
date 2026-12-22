/* search.js - global topic search + in-topic highlight search */
(function () {
  const strip = (s) => String(s || '').replace(/[`*]/g, '');
  function topicText(t) {
    const parts = [t.title, t.simple, t.detailed, t.why, t.internals];
    (t.shots || []).forEach((s) => parts.push(s.cap, s.exp, s.text));
    (t.code || []).forEach((c) => parts.push(c.title, c.code));
    (t.qa || []).forEach((q) => parts.push(q[0], q[1]));
    (t.concepts || []).forEach((c) => parts.push(c));
    return strip(parts.flat().join(' ')).toLowerCase();
  }
  const index = [];
  window.SearchIndex = {
    build(course) {
      course.chapters.forEach((ch) => ch.topics.forEach((t) => index.push({ ch, t, text: topicText(t) })));
    },
    query(q) {
      q = q.trim().toLowerCase();
      if (q.length < 2) return [];
      const words = q.split(/\s+/);
      return index
        .map((e) => {
          let score = 0;
          const title = e.t.title.toLowerCase();
          for (const w of words) {
            if (!e.text.includes(w)) return null;
            if (title.includes(w)) score += 10;
            score += Math.min(5, e.text.split(w).length - 1);
          }
          return { e, score };
        })
        .filter(Boolean)
        .sort((a, b) => b.score - a.score)
        .slice(0, 15)
        .map((r) => r.e);
    },
  };

  /* highlight inside the current topic */
  window.InTopic = {
    clear(root) {
      root.querySelectorAll('mark.hit').forEach((m) => {
        m.replaceWith(document.createTextNode(m.textContent));
        });
      root.normalize();
    },
    run(root, q) {
      this.clear(root);
      q = q.trim();
      if (q.length < 2) return 0;
      const re = new RegExp(q.replace(/[.*+?^${}()|[\]\\]/g, '\\$&'), 'gi');
      const walker = document.createTreeWalker(root, NodeFilter.SHOW_TEXT, {
        acceptNode: (n) => (n.parentElement.closest('script,style,mark') ? NodeFilter.FILTER_REJECT : NodeFilter.FILTER_ACCEPT),
      });
      const nodes = [];
      while (walker.nextNode()) nodes.push(walker.currentNode);
      let count = 0;
      nodes.forEach((n) => {
        if (!re.test(n.nodeValue)) return;
        re.lastIndex = 0;
        const frag = document.createDocumentFragment();
        let last = 0, m;
        while ((m = re.exec(n.nodeValue))) {
          frag.append(n.nodeValue.slice(last, m.index));
          const mk = document.createElement('mark');
          mk.className = 'hit';
          mk.textContent = m[0];
          frag.append(mk);
          last = m.index + m[0].length;
          count++;
        }
        frag.append(n.nodeValue.slice(last));
        n.replaceWith(frag);
      });
      const first = root.querySelector('mark.hit');
      if (first) {
        const d = first.closest('details');
        if (d) d.open = true;
        first.scrollIntoView({ block: 'center' });
      }
      root.querySelectorAll('mark.hit').forEach((m) => { const d = m.closest('details'); if (d) d.open = true; });
      return count;
    },
  };
})();
