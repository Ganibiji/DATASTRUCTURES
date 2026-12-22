/* app.js - rendering of topics, wiring of toolbar, lightbox, routing */
(function () {
  const C = window.COURSE;
  const $ = (id) => document.getElementById(id);
  const esc = (s) => String(s).replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;');
  /* inline format: `code`, **bold** (input is escaped first) */
  const fmt = (s) => esc(s).replace(/`([^`]+)`/g, '<code>$1</code>').replace(/\*\*([^*]+)\*\*/g, '<strong>$1</strong>');
  const KW = /\b(abstract|boolean|break|case|char|class|continue|double|else|final|for|if|import|int|long|new|package|private|public|return|static|string|void|while|true|false|null|this|switch|default)\b/;

  const CTAGS = { BASE: 'base', RECURSE: 'rec', WORK: 'work', TIP: 'tip', NOTE: 'note', OUT: 'out' };
  function highlight(code) {
    const re = /(\/\/[^\n]*|\/\*[\s\S]*?\*\/)|("(?:\\.|[^"\\])*")|(\b\d+(?:\.\d+)?\b)|(\b[A-Za-z_]\w*\b)|([\s\S])/g;
    let out = '', m, last = '';          // last = colour class of the previous comment line (continuation lines inherit it)
    while ((m = re.exec(code))) {
      if (m[1]) {
        const t = m[1].match(/^\/\/\s*\[(BASE|RECURSE|WORK|TIP|NOTE|OUT)\]/);
        const cls = t ? CTAGS[t[1]] : (m[1].startsWith('//') && last) || '';
        last = cls;
        out += `<span class="cm ${cls ? 'c-' + cls : ''}">${esc(m[1])}</span>`;
        continue;
      }
      if (!/^\s$/.test(m[0])) last = '';
      if (m[2]) out += `<span class="st">${esc(m[2])}</span>`;
      else if (m[3]) out += `<span class="nu">${m[3]}</span>`;
      else if (m[4]) out += KW.test(m[4]) && m[4] !== 'String' ? `<span class="kw">${m[4]}</span>` : esc(m[4]);
      else out += esc(m[5]);
    }
    return out;
  }
  const LEGEND = '<div class="legend"><b>Comment colours:</b> <span class="c-base">[BASE] stopping condition</span> <span class="c-rec">[RECURSE] recursive call</span> <span class="c-work">[WORK] work at this level</span> <span class="c-tip">[TIP] pitfall / edge case</span> <span class="c-out">[OUT] output</span> <span class="c-note">[NOTE] general note</span></div>';

  const list = (arr, cls) => `<ul class="tight ${cls || ''}">${arr.map((x) => `<li>${fmt(x)}</li>`).join('')}</ul>`;
  const paras = (v) => (Array.isArray(v) ? v : [v]).map((p) => (Array.isArray(p) ? list(p) : `<p>${fmt(p)}</p>`)).join('');
  const added = '<span class="origin added">Added explanation</span>';
  const fromCourse = '<span class="origin">From your course material</span>';

  function secWrap(n, id, title, body, tag) {
    if (!body) return '';
    return `<section class="sec" id="${id}" data-title="${esc(title)}"><h2><span class="n">${n}</span>${esc(title)}</h2>${tag ? tag + '<br>' : ''}${body}</section>`;
  }

  function shotHtml(s) {
    const text = s.text ? `<details class="ext"><summary>Extracted text</summary><pre>${esc(s.text)}</pre></details>` : '';
    const code = s.code ? `<details class="ext" open><summary>Extracted code (typed from the screenshot)</summary>${codeBox({ title: 'Transcribed from ' + s.f, origin: 'course', code: s.code, lang: 'java' }, true)}</details>` : '';
    const un = s.unclear ? `<div class="callout warn unclear"><strong>Flagged for manual review:</strong> ${fmt(s.unclear)}</div>` : '';
    return `<figure class="shot"><div class="imgwrap"><img loading="lazy" src="assets/screenshots/${s.f}" alt="${esc(s.cap)}" data-cap="${esc(s.cap)}"></div>
      <figcaption><div class="fn">${esc(s.f)}</div><div class="cap">${fmt(s.cap)}</div><div>${fmt(s.exp || '')}</div>${text}${code}${un}</figcaption></figure>`;
  }

  let boxN = 0;
  function codeBox(c, bare, t) {
    const tag = c.origin === 'course' ? '<span class="tag course">From your course</span>' : '<span class="tag added">Added example</span>';
    const fix = c.fix ? '<span class="tag fix">Correction noted</span>' : '';
    const id = 'cb' + (++boxN);
    const program = `<div class="codeblock"><div class="codehead"><span class="t">${esc(c.title)}</span>${tag}${fix}<button class="btn copy">Copy</button></div>${bare ? '' : LEGEND}<pre><code>${highlight(c.code)}</code></pre>` +
      (c.output ? `<div class="out"><div class="lbl">Expected output</div><pre>${esc(c.output)}</pre></div>` : '') + '</div>';
    if (bare) return program;
    let d = '';
    if (t && t.simple) d += `<h4>The problem</h4><p>${fmt(t.simple)}</p>`;
    if (t && t.detailed && t.detailed.length) d += `<h4>How to think about it</h4>${list(t.detailed)}`;
    if (c.walk && c.walk.length) d += `<h4>Line-by-line walkthrough</h4><table class="walk"><tr><th>Code</th><th>What it does</th></tr>${c.walk.map((w) => `<tr><td>${esc(w[0])}</td><td>${fmt(w[1])}</td></tr>`).join('')}</table>`;
    if (c.flow) d += `<h4>Execution trace</h4><p>${fmt(c.flow)}</p>`;
    if (c.output) d += `<h4>Output you should see</h4><pre class="plain">${esc(c.output)}</pre>`;
    if (t && t.internals) d += `<h4>How it works inside, and cost</h4><p>${fmt(t.internals)}</p>`;
    if (c.edge && c.edge.length) d += `<h4>Edge cases</h4>${list(c.edge)}`;
    if (t && t.mistakes && t.mistakes.length) d += `<h4>Common mistakes</h4>${list(t.mistakes)}`;
    if (c.fix) d += `<div class="callout warn"><strong>Correction:</strong> ${fmt(c.fix)}</div>`;
    return `<div class="tabbox" id="${id}"><div class="tabs" role="tablist"><button class="tab on" role="tab" data-p="prog">&#128187; Program</button><button class="tab" role="tab" data-p="exp">&#128214; Detailed explanation</button></div><div class="tabpane" data-pane="prog">${program}</div><div class="tabpane explain" data-pane="exp" hidden>${d}</div></div>`;
  }

  function renderTopic(t) {
    const ch = Nav.chapter(t.id);
    let n = 0;
    const S = (id, title, body, tag) => { if (!body) return ''; n++; return secWrap(n + '.', id, title, body, tag); };
    const tradeoffs = (t.pros || t.cons || t.use || t.avoid)
      ? `<div class="chapgrid">${[['Advantages', t.pros], ['Disadvantages', t.cons], ['When to use it', t.use], ['When to avoid it', t.avoid]].filter((x) => x[1]).map((x) => `<div class="card"><h3>${x[0]}</h3>${list(x[1])}</div>`).join('')}</div>` : '';
    const notes = t.notes ? `<div class="callout"><strong>Your typed note:</strong> ${fmt(t.notes)}</div>` : '';
    const review = (t.review || []).length ? `<div class="callout warn"><strong>Flagged for manual review</strong>${list(t.review)}</div>` : '';
    const corr = (t.corrections || []).length ? `<div class="callout warn"><strong>Corrections to the source</strong>${list(t.corrections)}</div>` : '';
    const body = [
      S('simple', 'Simple explanation', paras(t.simple || ''), added),
      S('detailed', 'Detailed technical explanation', paras(t.detailed || '') + tradeoffs, added),
      S('why', 'Why this concept is important', paras(t.why || ''), added),
      S('internals', 'How it works internally', paras(t.internals || ''), added),
      S('shots', 'Screenshots from your materials (' + (t.shots || []).length + ')', notes + review + corr + `<div class="gallery">${(t.shots || []).map(shotHtml).join('')}</div>`, fromCourse + ' &mdash; each image is shown unmodified; the text under it is an added explanation.'),
      S('code', 'Code examples and line-by-line walkthrough', (t.code || []).map((c) => codeBox(c, false, t)).join(''), 'Blocks tagged "From your course" are transcribed from your screenshots; "Added example" blocks are complete programs written for revision and compiled/run to confirm the output.'),
      S('uses', 'Real-world use cases', list(t.uses || [])),
      S('mistakes', 'Common mistakes', list(t.mistakes || [], 'bad')),
      S('practices', 'Best practices', list(t.practices || [])),
      S('qa', 'Interview questions and answers', (t.qa || []).map((q) => `<details class="qa"><summary>${fmt(q[0])}</summary><p>${fmt(q[1])}</p></details>`).join('')),
      S('exercises', 'Practice exercises', (t.exercises || []).map((e) => `<div class="ex"><span class="lvl ${e[0]}">${e[0]}</span><div>${fmt(e[1])}</div></div>`).join('')),
      S('summary', 'Summary and key takeaways', list(t.summary || [])),
    ].join('');
    const nb = Nav.neighbours(t.id);
    const pager = `<div class="pager">${nb.prev ? `<a href="#/${nb.prev.id}"><small>&larr; Previous</small>${esc(nb.prev.title)}</a>` : '<span style="flex:1"></span>'}${nb.next ? `<a class="next" href="#/${nb.next.id}"><small>Next &rarr;</small>${esc(nb.next.title)}</a>` : '<span style="flex:1"></span>'}</div>`;
    return `<h1>${esc(t.title)}</h1><div class="meta"><span class="tag">${esc(ch.title)}</span><span class="tag">${(t.shots || []).length} screenshots</span>${t.source ? `<span class="tag">Source: ${esc(t.source)}</span>` : ''}</div>${body}${pager}`;
  }

  function renderHome() {
    const p = Nav.progress();
    const plain = (x) => esc(String(x || '').replace(/[`*_]/g, ''));
    const cards = C.chapters.map((ch, ci) => {
      const done = ch.topics.filter((t) => Nav.isDone(t.id)).length;
      const pct = ch.topics.length ? Math.round((done / ch.topics.length) * 100) : 0;
      const rows = ch.topics.map((t, ti) => {
        const n = (t.shots || []).length, code = (t.code || []).length;
        return `<li><a class="sub${Nav.isDone(t.id) ? ' done' : ''}" href="#/${t.id}"><span class="subnum">${ci + 1}.${ti + 1}</span><span class="subbody"><span class="subtitle">${esc(t.title)}</span><span class="subsum">${plain((t.simple || '').slice(0, 110))}${(t.simple || '').length > 110 ? '...' : ''}</span><span class="submeta">${n} screenshot${n === 1 ? '' : 's'}${code ? ' &middot; ' + code + ' code example' + (code === 1 ? '' : 's') : ''}${Nav.isDone(t.id) ? ' &middot; &#10003; done' : ''}</span></span></a></li>`;
      }).join('');
      return `<section class="ovcard"><header><span class="ovnum">${ci + 1}</span><div><h3>${esc(ch.title)}</h3><div class="small muted">${ch.topics.length} topic${ch.topics.length === 1 ? '' : 's'} &middot; ${done} complete</div></div></header><div class="progress"><div class="progress-bar" style="width:${pct}%"></div></div><ul class="sublist">${rows}</ul></section>`;
    }).join('');
    return `<h1>Overview</h1><p class="muted">${esc(C.subtitle || '')}</p>
    <div class="callout"><strong>${p.d} of ${p.n}</strong> topics complete (${p.pct}%). Click any topic card to open it.</div>
    <div class="callout">&#128216; <a href="pocket-book.html"><strong>Open the Pocket Book</strong></a> - every program on one page with a memory line, code and LeetCode links.</div>
    <div class="ovgrid">${cards}</div>
    ${C.intro ? '<h2>About these notes</h2>' + paras(C.intro) : ''}`;
  }

  /* ---------- Problems & Code screen ---------- */
  function allProblems() {
    const out = [];
    C.chapters.forEach((ch, ci) => ch.topics.forEach((t) => (t.code || []).forEach((c, i) => out.push({ key: t.id + '.' + i, ch, ci, t, c, i }))));
    return out;
  }
  const statement = (c) => (window.STATEMENTS || {})[c.file] || '';
  function problemCards(probs) {
    return C.chapters.map((ch, ci) => {
      const items = probs.filter((p) => p.ch === ch);
      if (!items.length) return '';
      return `<section class="pgroup"><h2>${ci + 1}. ${esc(ch.title)}</h2><div class="pcards">${items.map((p) => `<a class="pcard" href="#/problems/${p.key}" data-q="${esc((p.c.title + ' ' + p.t.title + ' ' + statement(p.c)).toLowerCase())}"><span class="pnum">Problem ${probs.indexOf(p) + 1}</span><strong>${esc(p.c.title)}</strong><span class="pstmt">${esc(statement(p.c))}</span><span class="ptopic">${esc(p.t.title)}</span></a>`).join('')}</div></section>`;
    }).join('');
  }
  function renderProblems(sel) {
    const probs = allProblems();
    const cur = probs.find((p) => p.key === sel) || null;
    const tree = C.chapters.map((ch, ci) => {
      const items = probs.filter((p) => p.ch === ch);
      if (!items.length) return '';
      return `<div class="ptree-ch open"><button class="ptree-h" type="button"><span class="caret">&#9656;</span>${ci + 1}. ${esc(ch.title)} <span class="muted">(${items.length})</span></button><ul>${items.map((p) => `<li><a data-q="${esc((p.c.title + ' ' + p.t.title).toLowerCase())}" class="${cur && cur.key === p.key ? 'active' : ''}" href="#/problems/${p.key}"><span class="dot"></span>${esc(p.c.title)}</a></li>`).join('')}</ul></div>`;
    }).join('');
    let right;
    if (!cur) {
      right = `<h1>Problems &amp; Code</h1><p class="muted">Only the programs, no theory. Pick a card, or a problem in the tree on the left, to see its code, example output and a detailed explanation.</p>
        <div class="callout"><strong>${probs.length}</strong> problems across ${C.chapters.filter((ch) => probs.some((p) => p.ch === ch)).length} chapters.</div>
        ${problemCards(probs)}`;
    } else {
      const i = probs.indexOf(cur), prev = probs[i - 1], next = probs[i + 1];
      right = `<div class="pcrumb"><a href="#/problems">Problems</a> &rsaquo; ${esc(cur.ch.title)} &rsaquo; <b>${esc(cur.t.title)}</b></div>
        <h1>${esc(cur.c.title)}</h1>
        <div class="callout"><strong>Problem statement:</strong> ${esc(statement(cur.c))}</div>
        <p class="muted">From topic: <a href="#/${cur.t.id}">${esc(cur.t.title)}</a> &middot; problem ${i + 1} of ${probs.length}</p>
        ${codeBox(cur.c, false, cur.t)}
        <div class="pager">${prev ? `<a href="#/problems/${prev.key}"><small>&larr; Previous problem</small>${esc(prev.c.title)}</a>` : '<span></span>'}${next ? `<a class="next" href="#/problems/${next.key}"><small>Next problem &rarr;</small>${esc(next.c.title)}</a>` : '<span></span>'}</div>`;
    }
    return `<div class="pwrap"><nav class="ptree" aria-label="Problems"><div class="ptree-top"><a class="btn" href="#/">&larr; Overview</a></div><input id="pFilter" type="search" placeholder="Filter problems..." aria-label="Filter problems"><div id="ptreeBody">${tree}</div></nav><section class="pmain">${right}</section></div>`;
  }
  function routeProblems(sel) {
    current = null;
    document.body.classList.add('pmode');
    $('content').innerHTML = renderProblems(sel);
    $('crumbs').innerHTML = '<a href="#/">Overview</a> &rsaquo; <b>Problems &amp; Code</b>';
    ['bmBtn', 'doneBtn', 'printBtn'].forEach((b) => ($(b).hidden = b !== 'printBtn'));
    document.title = 'Problems & Code - DSA in Java';
    const act = document.querySelector('.ptree a.active'); if (act) act.scrollIntoView({ block: 'nearest' });
    window.scrollTo(0, 0);
  }
  document.addEventListener('click', (e) => {
    const h = e.target.closest && e.target.closest('.ptree-h'); if (h) h.parentElement.classList.toggle('open');
  });
  document.addEventListener('input', (e) => {
    if (e.target.id !== 'pFilter') return;
    const q = e.target.value.trim().toLowerCase();
    document.querySelectorAll('.ptree li').forEach((li) => { li.hidden = !!q && !li.firstChild.dataset.q.includes(q); });
    document.querySelectorAll('.pcard').forEach((a) => { a.hidden = !!q && !a.dataset.q.includes(q); });
    document.querySelectorAll('.pgroup').forEach((g) => { g.hidden = !!q && !g.querySelector('.pcard:not([hidden])'); });
    document.querySelectorAll('.ptree-ch').forEach((c) => { if (q) c.classList.add('open'); c.hidden = !!q && ![...c.querySelectorAll('li')].some((li) => !li.hidden); });
  });

  /* dropdown groups, matched against the "data structure" text of each row */
  const DS_GROUPS = [['Array', /\barrays?\b/i], ['ArrayList', /arraylist/i], ['String', /string/i], ['Matrix / grid', /matrix|grid|2d/i], ['Linked list', /linked list/i],
    ['Stack', /(^|[^l] )stacks?\b/i], ['Queue / Deque', /queue|deque/i], ['Binary tree', /binary tree/i], ['Binary search tree', /binary search tree/i], ['AVL tree', /avl/i],
    ['Segment tree', /segment tree/i], ['Recursion / call stack', /call stack|recursion/i], ['Backtracking', /backtracking/i], ['Two / three pointers', /pointers/i]];
  function applyCheatFilter() {
    const q = $('csFilter').value.trim().toLowerCase(), group = DS_GROUPS[$('csDs').value], ch = $('csCh').value;
    let shown = 0;
    const rows = document.querySelectorAll('.cheat-table tbody tr');
    rows.forEach((tr) => {
      tr.hidden = !((!q || tr.dataset.q.includes(q)) && (!group || group[1].test(tr.dataset.ds)) && (!ch || tr.dataset.ch === ch));
      if (!tr.hidden) shown++;
    });
    $('csCount').textContent = shown ? `Showing ${shown} of ${rows.length} problems` : 'No problems match these filters.';
  }
  function renderCheatSheet() {
    const rows = allProblems().map((p, n) => {
      const [ds = '', exp = '', hint = ''] = (window.CHEATSHEET || {})[p.c.file] || [];
      const q = [p.c.title, p.t.title, p.ch.title, statement(p.c), ds, exp, hint].join(' ').toLowerCase();
      return `<tr data-q="${esc(q)}" data-ds="${esc(ds)}" data-ch="${p.ci}"><td>${n + 1}</td><td><a href="#/problems/${p.key}"><strong>${esc(p.c.title)}</strong></a><div class="small">${esc(statement(p.c))}</div></td><td>${esc(ds)}</td><td><details><summary>View</summary><p><strong>Explanation:</strong> ${esc(exp)}</p><p><strong>Hint:</strong> ${esc(hint)}</p></details></td></tr>`;
    }).join('');
    const probs = allProblems();
    const dsOpts = DS_GROUPS.map(([name, re], i) => `<option value="${i}">${esc(name)} (${probs.filter((p) => re.test(((window.CHEATSHEET || {})[p.c.file] || [''])[0])).length})</option>`).join('');
    const chOpts = C.chapters.map((ch, ci) => { const n = probs.filter((p) => p.ch === ch).length; return n ? `<option value="${ci}">${ci + 1}. ${esc(ch.title)} (${n})</option>` : ''; }).join('');
    return `<div class="cheat"><h1>Cheat Sheet</h1><p class="muted">Which data structure to use for each problem. Open <b>View</b> for the explanation and hint.</p>
      <div class="cheat-tools"><input id="csFilter" type="search" placeholder="Filter by problem or data structure..." aria-label="Filter cheat sheet"><select id="csDs" aria-label="Filter by data structure"><option value="">All data structures</option>${dsOpts}</select><select id="csCh" aria-label="Filter by chapter"><option value="">All chapters</option>${chOpts}</select><button class="btn" id="csClear" type="button">Clear</button><button class="btn" id="csAll" type="button">Expand all</button></div>
      <p class="small muted" id="csCount" aria-live="polite">Showing ${probs.length} of ${probs.length} problems</p>
      <div class="cheat-scroll"><table class="walk cheat-table"><thead><tr><th>#</th><th>Problem</th><th>Data structure to use</th><th>Explanation &amp; hints</th></tr></thead><tbody>${rows}</tbody></table></div></div>`;
  }
  function routeCheatSheet() {
    current = null;
    document.body.classList.add('pmode');
    $('content').innerHTML = renderCheatSheet();
    $('crumbs').innerHTML = '<a href="#/">Overview</a> &rsaquo; <b>Cheat Sheet</b>';
    ['bmBtn', 'doneBtn', 'printBtn'].forEach((b) => ($(b).hidden = b !== 'printBtn'));
    document.title = 'Cheat Sheet - DSA in Java';
    window.scrollTo(0, 0);
  }
  document.addEventListener('input', (e) => {
    if (['csFilter', 'csDs', 'csCh'].includes(e.target.id)) applyCheatFilter();
  });
  document.addEventListener('click', (e) => {
    if (e.target.id !== 'csClear') return;
    ['csFilter', 'csDs', 'csCh'].forEach((id) => { $(id).value = ''; });
    applyCheatFilter();
  });
  document.addEventListener('click', (e) => {
    if (e.target.id !== 'csAll') return;
    const open = e.target.textContent === 'Expand all';
    document.querySelectorAll('.cheat-table details').forEach((d) => { d.open = open; });
    e.target.textContent = open ? 'Collapse all' : 'Expand all';
  });

  let current = null;
  function route() {
    const tab = /^#\/problems/.test(location.hash) ? 'problems' : location.hash === '#/cheatsheet' ? 'cheatsheet' : 'home';
    document.querySelectorAll('.mainnav a').forEach((a) => a.classList.toggle('active', a.dataset.nav === tab));
    if (tab === 'cheatsheet') { routeCheatSheet(); return; }
    const pm = location.hash.match(/^#\/problems(?:\/([\w.-]+))?$/);
    if (pm) { routeProblems(pm[1]); return; }
    document.body.classList.remove('pmode');
    const id = (location.hash.match(/^#\/([\w-]+)/) || [])[1];
    const t = id && Nav.get(id);
    const content = $('content');
    $('inSearch').value = ''; $('inCount').textContent = '';
    if (!t) {
      current = null;
      content.innerHTML = renderHome();
      $('crumbs').innerHTML = '';
      ['bmBtn', 'doneBtn', 'printBtn'].forEach((b) => ($(b).hidden = b !== 'printBtn'));
      $('toc').innerHTML = ''; $('concepts').innerHTML = ''; $('related').innerHTML = '';
      Nav.renderTree(C, null); Nav.renderLists(null);
      window.scrollTo(0, 0); return;
    }
    current = t;
    content.innerHTML = renderTopic(t);
    const ch = Nav.chapter(id);
    $('crumbs').innerHTML = `<a href="#/">Home</a> &rsaquo; ${esc(ch.title)} &rsaquo; <b>${esc(t.title)}</b>`;
    ['bmBtn', 'doneBtn', 'printBtn'].forEach((b) => ($(b).hidden = false));
    Nav.visit(id); Nav.renderTree(C, id); Nav.renderLists(id); syncButtons();
    $('toc').innerHTML = [...content.querySelectorAll('section.sec')].map((s) => `<li><a href="#/${id}" data-sec="${s.id}">${esc(s.dataset.title)}</a></li>`).join('');
    $('concepts').innerHTML = (t.concepts || []).map((c) => `<li>${fmt(c)}</li>`).join('') || '<li class="muted">-</li>';
    $('related').innerHTML = (t.related || []).filter(Nav.get).map((r) => `<li><a href="#/${r}">${esc(Nav.get(r).title)}</a></li>`).join('') || '<li class="muted">-</li>';
    document.body.classList.remove('nav-open');
    window.scrollTo(0, 0);
    document.title = t.title + ' - DSA in Java';
  }

  function syncButtons() {
    if (!current) return;
    const bm = Nav.isBm(current.id), dn = Nav.isDone(current.id);
    $('bmBtn').classList.toggle('on', bm); $('bmBtn').innerHTML = bm ? '&#9733; Bookmarked' : '&#9734; Bookmark';
    $('doneBtn').classList.toggle('on', dn); $('doneBtn').innerHTML = dn ? '&#10003; Completed' : '&#10003; Mark complete';
  }

  /* ---------- events ---------- */
  $('courseTitle').textContent = C.shortTitle || C.title;
  $('bmBtn').onclick = () => { Nav.toggleBm(current.id); syncButtons(); Nav.renderLists(current.id); };
  $('doneBtn').onclick = () => { Nav.toggleDone(current.id); syncButtons(); Nav.renderTree(C, current.id); Nav.renderLists(current.id); };
  document.addEventListener('click', (e) => {
    const b = e.target.closest && e.target.closest('.tab'); if (!b) return;
    const box = b.closest('.tabbox');
    box.querySelectorAll('.tab').forEach((x) => x.classList.toggle('on', x === b));
    box.querySelectorAll('.tabpane').forEach((p) => (p.hidden = p.dataset.pane !== b.dataset.p));
  });
  $('printBtn').onclick = () => window.print();
  $('menuBtn').onclick = () => document.body.classList.toggle('nav-open');
  $('expAll').onclick = () => Nav.expandAll(true);
  $('colAll').onclick = () => Nav.expandAll(false);
  $('courseTitle').style.cursor = 'pointer';
  $('courseTitle').onclick = () => (location.hash = '#/');

  $('inSearch').oninput = (e) => {
    if (!current) return;
    const n = InTopic.run($('content'), e.target.value);
    $('inCount').textContent = e.target.value.trim().length > 1 ? n + ' match' + (n === 1 ? '' : 'es') : '';
  };

  $('gSearch').oninput = (e) => {
    const r = SearchIndex.query(e.target.value), box = $('gResults');
    box.hidden = e.target.value.trim().length < 2;
    box.innerHTML = r.length ? '' : '<a>No matching topics</a>';
    r.forEach((x) => { const a = document.createElement('a'); a.href = '#/' + x.t.id; a.innerHTML = `${esc(x.t.title)}<small>${esc(x.ch.title)}</small>`; a.onclick = () => { box.hidden = true; }; box.append(a); });
  };

  document.addEventListener('click', (e) => {
    const cp = e.target.closest('.copy');
    if (cp) {
      const txt = cp.closest('.codeblock').querySelector('pre code').textContent;
      const done = () => { cp.textContent = 'Copied'; setTimeout(() => (cp.textContent = 'Copy'), 1200); };
      if (navigator.clipboard && window.isSecureContext !== false) navigator.clipboard.writeText(txt).then(done, fallback); else fallback();
      function fallback() { const ta = document.createElement('textarea'); ta.value = txt; document.body.append(ta); ta.select(); try { document.execCommand('copy'); done(); } catch (x) { cp.textContent = 'Copy failed'; } ta.remove(); }
      return;
    }
    const sec = e.target.closest('[data-sec]');
    if (sec) { e.preventDefault(); const el = document.getElementById(sec.dataset.sec); if (el) el.scrollIntoView({ behavior: 'smooth' }); return; }
    const img = e.target.closest('figure.shot img');
    if (img) openLb(img);
  });

  /* lightbox with zoom */
  let zoom = 1;
  const lbImg = $('lbImg');
  function applyZoom() { lbImg.style.maxWidth = zoom === 1 ? '100%' : 'none'; lbImg.style.width = zoom === 1 ? '' : lbImg.naturalWidth * zoom + 'px'; }
  function openLb(img) { zoom = 1; lbImg.src = img.src; $('lbCap').textContent = img.dataset.cap; applyZoom(); $('lightbox').hidden = false; }
  $('lbIn').onclick = () => { zoom = Math.min(zoom + 0.5, 5); applyZoom(); };
  $('lbOut').onclick = () => { zoom = Math.max(zoom - 0.5, 0.5); applyZoom(); };
  $('lbReset').onclick = () => { zoom = 1; applyZoom(); };
  $('lbClose').onclick = () => ($('lightbox').hidden = true);
  document.addEventListener('keydown', (e) => { if (e.key === 'Escape') $('lightbox').hidden = true; });
  $('lightbox').addEventListener('click', (e) => { if (e.target.id === 'lbStage') $('lightbox').hidden = true; });

  SearchIndex.build(C); Nav.init(C);
  window.addEventListener('hashchange', route);
  route();
})();
