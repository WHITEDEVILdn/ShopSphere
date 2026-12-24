const filters = document.getElementById('filters');
const grid = document.getElementById('products');
const details = document.getElementById('details');
let page = 0;
let requestNumber = 0;
let searchTimer;
let savedIds = new Set();
try { savedIds = new Set(JSON.parse(localStorage.getItem('shopSaved') || '[]')); } catch {}
let savedOnly = false;
let currentItems = [];
function renderItems() {
  const items = currentItems.filter(p => (!savedOnly || savedIds.has(p.id)) && (document.getElementById('availability').value !== 'stock' || p.stock > 0));
  grid.replaceChildren(...items.map(card));
  if (!items.length) grid.textContent = 'No matching products on this page.';
  document.getElementById('resultCount').textContent = `${items.length} products shown on this page`;
}
function toggleSaved(product, button) {
  if (savedIds.has(product.id)) savedIds.delete(product.id); else savedIds.add(product.id);
  try { localStorage.setItem('shopSaved', JSON.stringify([...savedIds])); } catch {}
  button.textContent = savedIds.has(product.id) ? '♥' : '♡';
  button.setAttribute('aria-pressed', String(savedIds.has(product.id)));
  if (savedOnly) renderItems();
}


function productImage(product) {
  const image = el('img', { src: product.imageUrl || '/images/electronics.svg', alt: product.name, loading: 'lazy' });
  image.onerror = () => { image.onerror = null; image.src = '/images/electronics.svg'; };
  return image;
}
async function addToCart(product, quantity, button) {
  button.disabled = true;
  try {
    await api('/api/cart', 'POST', { productId: product.id, quantity });
    toast(`${product.name} added to cart`);
    renderNav();
  } catch (error) { fail(error); }
  finally { button.disabled = product.stock <= 0; }
}
function card(product) {
  const add = el('button', { disabled: product.stock <= 0 }, product.stock > 0 ? 'Add to cart' : 'Sold out');
  add.onclick = () => addToCart(product, 1, add);
  const view = el('button', { className: 'secondary', onclick: () => showDetails(product) }, 'Quick view');
  const heart = el('button', { className: 'heart', type: 'button' }, savedIds.has(product.id) ? '♥' : '♡');
  heart.setAttribute('aria-label', 'Save ' + product.name);
  heart.setAttribute('aria-pressed', String(savedIds.has(product.id)));
  heart.onclick = () => toggleSaved(product, heart);
  const photo = el('div', { className: 'product-photo' }, productImage(product), el('span', { className: 'stock-badge' + (product.stock > 0 ? '' : ' out') }, product.stock > 0 ? 'In stock' : 'Sold out'), heart);
  return el('article', { className: 'card' }, photo,
    el('h3', {}, product.name), el('strong', {}, money(product.price)),
    el('span', { className: 'stock' }, product.stock > 0 ? `${product.stock} available` : 'Out of stock'),
    el('div', { className: 'card-actions' }, view, add));
}
function showDetails(product) {
  const quantity = el('input', { type: 'number', min: '1', max: String(product.stock), value: '1', disabled: product.stock <= 0 });
  quantity.setAttribute('aria-label', 'Quantity');
  const total = el('strong', {}, money(product.price));
  quantity.oninput = () => { total.textContent = money(product.price * (Number(quantity.value) || 0)); };
  const add = el('button', { disabled: product.stock <= 0 }, 'Add to cart');
  add.onclick = () => {
    if (!quantity.checkValidity() || !Number.isInteger(Number(quantity.value)) || Number(quantity.value) < 1) { quantity.reportValidity(); return; }
    addToCart(product, Number(quantity.value), add);
  };
  details.replaceChildren(el('h2', { id: 'detailTitle' }, product.name), productImage(product),
    el('p', {}, product.description || ''), el('p', {}, product.specifications || ''),
    el('p', {}, `${money(product.price)} · ${product.stock} in stock`),
    el('div', { className: 'bar' }, quantity, total, add, el('button', { className: 'secondary', onclick: () => details.close() }, 'Close')));
  details.showModal();
}
function updateCategories() {
  document.querySelectorAll('#categories button').forEach(button => button.setAttribute('aria-pressed', String(button.dataset.category === filters.elements.categoryId.value)));
}
async function load() {
  const currentRequest = ++requestNumber;
  const query = new URLSearchParams(Object.entries(formData(filters)).filter(([, value]) => value));
  query.set('page', page);
  grid.replaceChildren(...Array.from({ length: 4 }, () => el('div', { className: 'card skeleton' })));
  grid.setAttribute('aria-busy', 'true');
  document.getElementById('prev').disabled = true;
  document.getElementById('next').disabled = true;
  updateCategories();
  try {
    const result = await api('/api/products?' + query);
    if (currentRequest !== requestNumber) return;
    currentItems = result.items; renderItems();
    if (!result.items.length) grid.textContent = 'No products match your search. Try changing the filters.';
    document.getElementById('pageInfo').textContent = `Page ${page + 1} of ${Math.max(result.totalPages, 1)}`;
    document.getElementById('prev').disabled = page === 0;
    document.getElementById('next').disabled = page + 1 >= result.totalPages;
  } catch (error) { if (currentRequest === requestNumber) grid.replaceChildren(el('p', {}, error.message), el('button', { onclick: load }, 'Try again')); }
  finally { if (currentRequest === requestNumber) grid.setAttribute('aria-busy', 'false'); }
}
function applyFilters() {
  clearTimeout(searchTimer);
  const min = filters.elements.minPrice.value;
  const max = filters.elements.maxPrice.value;
  if (min !== '' && max !== '' && Number(min) > Number(max)) { toast('Minimum price must not exceed maximum price.'); return; }
  page = 0;
  load();
}
filters.onsubmit = event => { event.preventDefault(); applyFilters(); };
filters.onreset = () => setTimeout(applyFilters, 0);
filters.elements.search.oninput = () => { clearTimeout(searchTimer); searchTimer = setTimeout(applyFilters, 350); };
filters.elements.categoryId.onchange = applyFilters;
filters.elements.sort.onchange = applyFilters;
document.getElementById('prev').onclick = () => { if (page > 0) { page--; load(); } };
document.getElementById('next').onclick = () => { page++; load(); };
api('/api/categories').then(categories => {
  const categoryBox = document.getElementById('categories');
  for (const category of [{ id: '', name: 'All categories' }, ...categories]) {
    if (category.id !== '') filters.elements.categoryId.append(el('option', { value: category.id }, category.name));
    const button = el('button', { type: 'button', onclick: () => { filters.elements.categoryId.value = category.id; applyFilters(); } }, category.name);
    const symbols = { 'All categories': '▦', Accessories: '⌚', Electronics: '▣', Fashion: '♧', Footwear: '♢', 'Home and Living': '⌂', 'Sports and Fitness': '⚡' };
    const icon = el('span', { className: 'category-icon' }, symbols[category.name] || '▦');
    icon.setAttribute('aria-hidden', 'true');
    button.prepend(icon);
    button.dataset.category = String(category.id);
    categoryBox.append(button);
  }
  updateCategories();
}).catch(fail);
const banners = [ ['Upgrade your lifestyle.', 'Electronics, fashion, home & more.'], ['Refresh your everyday style.', 'Discover fashion, footwear and accessories.'], ['Move better. Live better.', 'Explore fitness and everyday essentials.'] ];
let banner = 0;
function changeBanner(direction) {
  banner = (banner + direction + banners.length) % banners.length;
  document.getElementById('heroTitle').textContent = banners[banner][0];
  document.getElementById('heroText').textContent = banners[banner][1];
  document.querySelector(".hero").dataset.slide = String(banner);
}
document.getElementById('heroPrev').onclick = () => changeBanner(-1);
document.getElementById('heroNext').onclick = () => changeBanner(1);
try { document.body.classList.toggle('dark', localStorage.getItem('shopTheme') === 'dark'); } catch {}
document.getElementById('theme').onclick = () => {
  const dark = document.body.classList.toggle('dark');
  try { localStorage.setItem('shopTheme', dark ? 'dark' : 'light'); } catch {}
};
load();

const topSearch = document.getElementById('topSearch');
topSearch.oninput = () => { filters.elements.search.value = topSearch.value; filters.elements.search.oninput(); };
filters.elements.search.addEventListener('input', () => topSearch.value = filters.elements.search.value);
filters.addEventListener('reset', () => { topSearch.value = ''; });
document.getElementById('availability').onchange = renderItems;
document.getElementById('saved').onclick = function () { savedOnly = !savedOnly; this.setAttribute('aria-pressed', String(savedOnly)); this.textContent = savedOnly ? '♥ Saved on this page' : '♡ Saved'; renderItems(); };
document.getElementById('layout').onclick = function () { const list = grid.classList.toggle('list-view'); this.setAttribute('aria-pressed', String(list)); this.textContent = list ? '▦ Grid view' : '☷ List view'; };
