import { Heart, ShoppingCart, Star } from 'lucide-react';
import { useEffect, useState } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { addWishlist } from '../../api/cartApi';
import { getBook, getBookReviews, submitReview } from '../../api/bookApi';
import Loading from '../../components/common/Loading.jsx';
import { useAuth } from '../../contexts/AuthContext.jsx';
import { useCart } from '../../contexts/CartContext.jsx';
import { currency } from '../../utils/formatters.js';

export default function BookDetails() {
  const { bookId } = useParams();
  const navigate = useNavigate();
  const { isAuthenticated } = useAuth();
  const { addToCart } = useCart();
  const [book, setBook] = useState(null);
  const [reviews, setReviews] = useState([]);
  const [review, setReview] = useState({ bookId: Number(bookId), rating: 5, reviewTitle: '', reviewComment: '' });

  useEffect(() => {
    Promise.all([getBook(bookId), getBookReviews(bookId)]).then(([bookResponse, reviewResponse]) => {
      setBook(bookResponse.data);
      setReviews(reviewResponse.data.content || []);
    });
  }, [bookId]);

  const requireAuth = () => {
    if (!isAuthenticated) {
      navigate('/login');
      return false;
    }
    return true;
  };

  if (!book) return <Loading />;

  return (
    <section className="container page-section">
      <div className="book-detail">
        <img src={book.imageUrl || `https://picsum.photos/seed/book-${book.bookId}/420/560`} alt={book.title} />
        <div>
          <p className="eyebrow">{book.categoryName}</p>
          <h1>{book.title}</h1>
          <p className="muted-text">by {book.author}</p>
          <div className="book-rating"><Star size={18} fill="currentColor" /> {book.averageRating} ({book.reviewCount} reviews)</div>
          <div className="detail-price">{currency(book.discountedPrice || book.price)}</div>
          <p>{book.description}</p>
          <dl className="details-list">
            <div><dt>ISBN</dt><dd>{book.isbn}</dd></div>
            <div><dt>Publisher</dt><dd>{book.publisher || '-'}</dd></div>
            <div><dt>Language</dt><dd>{book.language}</dd></div>
            <div><dt>Stock</dt><dd>{book.stockQuantity}</dd></div>
          </dl>
          <div className="d-flex gap-2">
            <button className="btn btn-primary" onClick={() => requireAuth() && addToCart(book.bookId, 1)}><ShoppingCart size={18} /> Add to Cart</button>
            <button className="btn btn-outline-primary" onClick={() => requireAuth() && addWishlist(book.bookId)}><Heart size={18} /> Wishlist</button>
          </div>
        </div>
      </div>

      <div className="reviews-section">
        <h2>Reviews</h2>
        {isAuthenticated && (
          <form className="review-form" onSubmit={(event) => {
            event.preventDefault();
            submitReview(review).then(() => getBookReviews(bookId).then((response) => setReviews(response.data.content || [])));
          }}>
            <select className="form-select" value={review.rating} onChange={(e) => setReview({ ...review, rating: Number(e.target.value) })}>
              {[5, 4, 3, 2, 1].map((rating) => <option key={rating} value={rating}>{rating} stars</option>)}
            </select>
            <input className="form-control" placeholder="Review title" value={review.reviewTitle} onChange={(e) => setReview({ ...review, reviewTitle: e.target.value })} />
            <textarea className="form-control" placeholder="Write your review" value={review.reviewComment} onChange={(e) => setReview({ ...review, reviewComment: e.target.value })} />
            <button className="btn btn-primary">Submit Review</button>
          </form>
        )}
        <div className="review-list">
          {reviews.map((item) => (
            <article key={item.reviewId} className="review-item">
              <strong>{item.reviewTitle || 'Reader review'}</strong>
              <span>{item.rating} stars by {item.userFullName}</span>
              <p>{item.reviewComment}</p>
            </article>
          ))}
        </div>
      </div>
    </section>
  );
}
