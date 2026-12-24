async function api(path, method = 'GET', body) {
  const headers = {};
  if (method !== 'GET') {
    const response = await fetch('/api/auth/csrf');
    if (!response.ok) throw new Error('Could not start a secure request.');
    const csrf = await response.json();
    headers[csrf.headerName] = csrf.token;
  }
  if (body !== undefined) headers['Content-Type'] = 'application/json';
  const response = await fetch(path, { method, headers, body: body === undefined ? undefined : JSON.stringify(body) });
  const text = await response.text();
  let data = null;
  try { data = text ? JSON.parse(text) : null; } catch { data = null; }
  if (!response.ok) throw Object.assign(new Error(data?.message || 'Request failed'), { status: response.status });
  return data;
}
// Append strings as text, not HTML.
function el(tag, props = {}, ...children) {
  const node = Object.assign(document.createElement(tag), props);
  node.append(...children);
  return node;
}
const money = n => '₹' + Number(n).toLocaleString('en-IN', { maximumFractionDigits: 2 });
const formData = form => Object.fromEntries(new FormData(form));
let toastTimer;
function toast(message) {
  const box = document.getElementById('toast');
  if (!box) return;
  box.textContent = message;
  clearTimeout(toastTimer);
  toastTimer = setTimeout(() => box.textContent = '', 3000);
}
function fail(error) {
  if (error.status === 401) location.href = '/login.html';
  else toast(error.message);
}
async function renderNav() {
  const nav = document.getElementById('nav');
  if (!nav) return;
  const link = (href, text) => el('a', { href }, text);
  try {
    const me = await api('/api/profile');
    const logout = el('button', { onclick: async () => {
      try { await api('/api/auth/logout', 'POST'); location.href = '/'; } catch (error) { fail(error); }
    } }, 'Logout');
    const items = [el('span', {}, me.fullName)];
    if (me.role === 'CUSTOMER') {
      const cart = await api('/api/cart');
      items.push(link('/cart.html', `🛒 Cart (${cart.itemCount})`), link('/orders.html', 'Orders'));
    }
    nav.replaceChildren(...items, logout);
  } catch { nav.replaceChildren(link('/login.html', 'Sign in'), link('/cart.html', '🛒 Cart')); }
}
renderNav();
