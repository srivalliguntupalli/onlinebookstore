import { useEffect, useState } from 'react';
import { getWishlist, removeWishlist } from '../api/cartApi';
import BookGrid from '../components/books/BookGrid.jsx';
import Loading from '../components/common/Loading.jsx';

export default function Wishlist() {
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);

  const load = () => getWishlist().then((response) => setItems(response.data)).finally(() => setLoading(false));

  useEffect(() => { load(); }, []);

  if (loading) return <Loading />;

  return (
    <section className="container page-section">
      <h1>Wishlist</h1>
      <BookGrid books={items.map((item) => item.book)} />
      {items.length > 0 && (
        <div className="wishlist-actions">
          {items.map((item) => (
            <button key={item.wishlistId} className="btn btn-outline-danger btn-sm" onClick={() => removeWishlist(item.book.bookId).then(load)}>
              Remove {item.book.title}
            </button>
          ))}
        </div>
      )}
    </section>
  );
}
