import { useEffect, useState } from 'react';
import { useSearchParams } from 'react-router-dom';
import { searchBooks } from '../../api/bookApi';
import BookGrid from '../../components/books/BookGrid.jsx';
import Loading from '../../components/common/Loading.jsx';

export default function SearchResults() {
  const [params] = useSearchParams();
  const [books, setBooks] = useState([]);
  const [loading, setLoading] = useState(true);
  const keyword = params.get('keyword') || '';

  useEffect(() => {
    searchBooks({ keyword })
      .then((response) => setBooks(response.data.content || []))
      .finally(() => setLoading(false));
  }, [keyword]);

  return (
    <section className="container page-section">
      <h1>Search Results</h1>
      <p className="muted-text">Showing results for "{keyword}"</p>
      {loading ? <Loading /> : <BookGrid books={books} />}
    </section>
  );
}
