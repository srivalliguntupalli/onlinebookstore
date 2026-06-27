import { Heart, ShoppingCart, Star } from 'lucide-react';
import { Link, useNavigate } from 'react-router-dom';
import { addWishlist } from '../../api/cartApi';
import { useAuth } from '../../contexts/AuthContext.jsx';
import { useCart } from '../../contexts/CartContext.jsx';
import { currency } from '../../utils/formatters.js';

export default function BookCard({ book }) {
  const { isAuthenticated } = useAuth();
  const { addToCart } = useCart();
  const navigate = useNavigate();

  const requireAuth = () => {
    if (!isAuthenticated) {
      navigate('/login');
      return false;
    }
    return true;
  };

  return (
    <article className="book-card">
      <Link to={`/books/${book.bookId}`} className="book-cover">
        {Number(book.discountPercent) > 0 && <span className="discount-badge">{Number(book.discountPercent).toFixed(0)}% OFF</span>}
        <img src={book.imageUrl || `https://picsum.photos/seed/book-${book.bookId}/360/480`} alt={book.title} />
      </Link>
      <div className="book-body">
        <div className="book-meta">
          <span>{book.categoryName}</span>
          <span>{book.availability === 'IN_STOCK' ? 'In stock' : 'Limited'}</span>
        </div>
        <Link to={`/books/${book.bookId}`} className="book-title">{book.title}</Link>
        <div className="book-author">{book.author}</div>
        <div className="book-rating"><Star size={16} fill="currentColor" /> {book.averageRating || 0} ({book.reviewCount || 0})</div>
        <div className="book-price">
          <strong>{currency(book.discountedPrice || book.price)}</strong>
          {Number(book.discountPercent) > 0 && <span>{currency(book.price)}</span>}
        </div>
        <div className="book-actions">
          <button className="btn btn-primary btn-sm" onClick={() => requireAuth() && addToCart(book.bookId, 1)}><ShoppingCart size={16} /> Add to Cart</button>
          <button className="btn btn-outline-primary btn-sm icon-only" aria-label="Add to wishlist" onClick={() => requireAuth() && addWishlist(book.bookId)}><Heart size={16} /></button>
        </div>
      </div>
    </article>
  );
}
