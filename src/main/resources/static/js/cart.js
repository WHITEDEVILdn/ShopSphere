const checkout = document.getElementById('checkout');

function show(cart) {
  const items = document.getElementById('items');
  items.replaceChildren(...cart.items.map(line => {
    const id = line.product.id;
    const set = quantity => change('PUT', id, { productId: id, quantity });
    return el('div', { className: 'bar' }, el('span', {}, `${line.product.name}: ${money(line.lineTotal)}`),
      el('button', { disabled: line.quantity === 1, onclick: () => set(line.quantity - 1) }, '−'),
      el('span', {}, line.quantity),
      el('button', { onclick: () => set(line.quantity + 1) }, '+'),
      el('button', { onclick: () => change('DELETE', id) }, 'Remove'));
  }));
  if (!cart.items.length) items.textContent = 'Your cart is empty.';
  document.getElementById('total').textContent = `Subtotal: ${money(cart.total)}`;
  checkout.hidden = !cart.items.length;
}
async function change(method, id, body) {
  try {
    show(await api('/api/cart/' + id, method, body));
    renderNav();
  } catch (e) { fail(e); }
}
checkout.onsubmit = async e => {
  e.preventDefault();
  const button = checkout.querySelector('button');
  button.disabled = true; // prevents a double order
  try {
    const order = await api('/api/orders', 'POST', formData(checkout));
    location.href = '/orders.html?placed=' + encodeURIComponent(order.reference);
  } catch (error) { fail(error); button.disabled = false; }
};
api('/api/cart').then(show).catch(fail);
