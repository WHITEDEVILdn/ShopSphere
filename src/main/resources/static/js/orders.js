async function loadOrders() {
  const box = document.getElementById('orders');
  try {
    const orders = await api('/api/orders');
    box.replaceChildren(...orders.map(order => {
      const card = el('article', { className: 'card' },
        el('h3', {}, `${order.reference} · ${order.status}`),
        ...order.items.map(i => el('span', {}, `${i.productName} × ${i.quantity} at ${money(i.unitPrice)}`)),
        el('strong', {}, `Discount ${money(order.discount)} · Total ${money(order.total)}`),
        el('span', {}, `Ship to ${order.shippingName}, ${order.shippingAddress}, ${order.shippingCity}`));
      if (['PLACED', 'CONFIRMED'].includes(order.status)) {
        card.append(el('button', { onclick: async () => {
          try {
            await api(`/api/orders/${order.reference}/cancel`, 'POST');
            loadOrders();
          } catch (e) { fail(e); }
        } }, 'Cancel order'));
      }
      return card;
    }));
    if (!orders.length) box.textContent = 'No orders yet.';
  } catch (e) { fail(e); }
}
const placed = new URLSearchParams(location.search).get('placed');
if (placed) toast('Order placed: ' + placed);
loadOrders();
