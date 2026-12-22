/* navigation.js - sidebar tree, persistence (localStorage), routing helpers */
(function () {
  const KEY = 'dsa-java-notes-v1';
  let state = { done: {}, bookmarks: [], recent: [], openChapters: {} };
  try { Object.assign(state, JSON.parse(localStorage.getItem(KEY) || '{}')); } catch (e) { /* ignore */ }
  const save = () => { try { localStorage.setItem(KEY, JSON.stringify(state)); } catch (e) { /* ignore */ } };

  const flat = [];
  const byId = {};
  const chapterOf = {};

  const Nav = {
    state,
    init(course) {
      course.chapters.forEach((ch) => ch.topics.forEach((t) => { flat.push(t); byId[t.id] = t; chapterOf[t.id] = ch; }));
    },
    all: () => flat,
    get: (id) => byId[id],
    chapter: (id) => chapterOf[id],
    neighbours(id) { const i = flat.findIndex((t) => t.id === id); return { prev: flat[i - 1], next: flat[i + 1] }; },
    isDone: (id) => !!state.done[id],
    toggleDone(id) { state.done[id] ? delete state.done[id] : (state.done[id] = Date.now()); save(); },
    isBm: (id) => state.bookmarks.includes(id),
    toggleBm(id) { const i = state.bookmarks.indexOf(id); i < 0 ? state.bookmarks.push(id) : state.bookmarks.splice(i, 1); save(); },
    visit(id) { state.recent = [id, ...state.recent.filter((x) => x !== id)].slice(0, 8); save(); },
    setOpen(chId, open) { state.openChapters[chId] = open; save(); },
    progress() { const n = flat.length; const d = flat.filter((t) => state.done[t.id]).length; return { d, n, pct: n ? Math.round((d / n) * 100) : 0 }; },

    renderTree(course, activeId) {
      const tree = document.getElementById('tree');
      tree.innerHTML = '';
      const ov = document.getElementById('ovLink'); if (ov) ov.classList.toggle('active', !activeId);
      course.chapters.forEach((ch) => {
        const hasActive = ch.topics.some((t) => t.id === activeId);
        const open = hasActive || state.openChapters[ch.id];
        const div = document.createElement('div');
        div.className = 'chapter' + (open ? ' open' : '');
        div.dataset.ch = ch.id;
        const doneN = ch.topics.filter((t) => state.done[t.id]).length;
        const b = document.createElement('button');
        b.setAttribute('aria-expanded', !!open);
        b.innerHTML = `<span class="caret">&#9656;</span><span></span>`;
        b.lastChild.textContent = `${ch.title} (${doneN}/${ch.topics.length})`;
        b.onclick = () => { const o = div.classList.toggle('open'); b.setAttribute('aria-expanded', o); Nav.setOpen(ch.id, o); };
        const ul = document.createElement('ul');
        ch.topics.forEach((t) => {
          const li = document.createElement('li');
          const a = document.createElement('a');
          a.href = '#/' + t.id;
          a.className = (state.done[t.id] ? 'done ' : '') + (t.id === activeId ? 'active' : '');
          a.innerHTML = '<span class="dot"></span><span></span>';
          a.lastChild.textContent = t.title;
          li.append(a); ul.append(li);
        });
        div.append(b, ul); tree.append(div);
      });
    },
    renderLists(activeId) {
      const mk = (ul, ids, empty) => {
        ul.innerHTML = '';
        if (!ids.length) { ul.innerHTML = `<li class="muted">${empty}</li>`; return; }
        ids.filter((id) => byId[id]).forEach((id) => {
          const li = document.createElement('li'); const a = document.createElement('a');
          a.href = '#/' + id; a.textContent = byId[id].title; li.append(a); ul.append(li);
        });
      };
      mk(document.getElementById('bmList'), state.bookmarks, 'None yet');
      mk(document.getElementById('recentList'), state.recent.filter((x) => x !== activeId), 'Nothing yet');
      const p = Nav.progress();
      document.getElementById('progBar').style.width = p.pct + '%';
      document.getElementById('progText').textContent = `${p.d} of ${p.n} topics complete (${p.pct}%)`;
    },
    expandAll(open) {
      document.querySelectorAll('.chapter').forEach((c) => { c.classList.toggle('open', open); Nav.setOpen(c.dataset.ch, open); });
    },
  };
  window.Nav = Nav;
})();
