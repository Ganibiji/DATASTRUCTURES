/* theme.js - light/dark switch shared with the Pocket Book, and the header height used by the layout */
(function () {
  const KEY = 'dsa-pocket-mode';
  const buttons = document.querySelectorAll('.theme button');
  const set = (mode) => {
    document.body.dataset.mode = mode;
    buttons.forEach((b) => b.setAttribute('aria-pressed', b.dataset.mode === mode));
  };
  let saved;
  try { saved = localStorage.getItem(KEY); } catch (e) { /* ignore */ }
  set(saved || 'light');
  buttons.forEach((b) => (b.onclick = () => {
    set(b.dataset.mode);
    try { localStorage.setItem(KEY, b.dataset.mode); } catch (e) { /* ignore */ }
  }));
  const bar = document.querySelector('.topbar');
  if (bar && window.ResizeObserver) {
    new ResizeObserver(() => document.documentElement.style.setProperty('--top-h', bar.offsetHeight + 'px')).observe(bar);
  }
})();
