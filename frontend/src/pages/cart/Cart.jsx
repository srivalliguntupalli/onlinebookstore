import { Trash2 } from 'lucide-react';
import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { getCart, removeCartItem, updateCart } from '../../api/cartApi';
import EmptyState from '../../components/common/EmptyState.jsx';
import Loading from '../../components/common/Loading.jsx';
import { useCart } from '../../contexts/CartContext.jsx';
import { currency } from '../../utils/formatters.js';

export default function Cart() {
  const { setCart } = useCart();
  const [cart, setLocalCart] = useState(null);

  const load = () => getCart().then((response) => {
    setLocalCart(response.data);
    setCart(response.data);
  });

  useEffect(() => { load(); }, []);

  if (!cart) return <Loading />;
  if (!cart.items?.length) return <section className="container page-section"><EmptyState title="Your cart is empty" /></section>;

  return (
    <section className="container page-section">
      <h1>Cart</h1>
      <div className="cart-layout">
        <div className="cart-list">
          {cart.items.map((item) => (
            <div className="cart-row" key={item.cartId}>
              <img src={item.book.imageUrl || `https://picsum.photos/seed/book-${item.book.bookId}/120/160`} alt={item.book.title} />
              <div>
                <strong>{item.book.title}</strong>
                <span>{currency(item.book.discountedPrice)}</span>
              </div>
              <input className="form-control" type="number" min="1" value={item.quantity} onChange={(e) => updateCart({ bookId: item.book.bookId, quantity: Number(e.target.value) }).then(load)} />
              <strong>{currency(item.lineTotal)}</strong>
              <button className="btn btn-outline-danger icon-only" onClick={() => removeCartItem(item.book.bookId).then(load)}><Trash2 size={16} /></button>
            </div>
          ))}
        </div>
        <aside className="summary-panel">
          <h2>Summary</h2>
          <p><span>Subtotal</span><strong>{currency(cart.subtotal)}</strong></p>
          <p><span>Tax</span><strong>{currency(cart.tax)}</strong></p>
          <p><span>Total</span><strong>{currency(cart.grandTotal)}</strong></p>
          <Link className="btn btn-primary w-100" to="/checkout">Checkout</Link>
        </aside>
      </div>
    </section>
  );
}
