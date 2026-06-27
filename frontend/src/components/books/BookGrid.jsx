import EmptyState from '../common/EmptyState.jsx';
import BookCard from './BookCard.jsx';

export default function BookGrid({ books = [] }) {
  if (!books.length) {
    return <EmptyState title="No books found" text="Try changing search or filter options." />;
  }

  return (
    <div className="book-grid">
      {books.map((book) => <BookCard key={book.bookId} book={book} />)}
    </div>
  );
}
