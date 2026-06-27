import { useEffect, useState } from 'react';
import { searchBooks, getCategories } from '../../api/bookApi';
import BookGrid from '../../components/books/BookGrid.jsx';
import Loading from '../../components/common/Loading.jsx';

export default function BookListing() {
  const [books, setBooks] = useState([]);
  const [categories, setCategories] = useState([]);
  const [filters, setFilters] = useState({ keyword: '', categoryId: '', minPrice: '', maxPrice: '', sort: 'title,asc' });
  const [loading, setLoading] = useState(true);

  const load = () => {
    setLoading(true);
    const params = Object.fromEntries(Object.entries(filters).filter(([, value]) => value !== ''));
    Promise.all([searchBooks(params), getCategories()])
      .then(([bookResponse, categoryResponse]) => {
        setBooks(bookResponse.data.content || []);
        setCategories(categoryResponse.data);
      })
      .finally(() => setLoading(false));
  };

  useEffect(() => { load(); }, []);

  return (
    <section className="container page-section">
      <div className="section-heading">
        <h1>Book Listing</h1>
      </div>
      <form className="filter-bar" onSubmit={(event) => { event.preventDefault(); load(); }}>
        <input className="form-control" placeholder="Search title, author, ISBN" value={filters.keyword} onChange={(e) => setFilters({ ...filters, keyword: e.target.value })} />
        <select className="form-select" value={filters.categoryId} onChange={(e) => setFilters({ ...filters, categoryId: e.target.value })}>
          <option value="">All categories</option>
          {categories.map((category) => <option key={category.categoryId} value={category.categoryId}>{category.categoryName}</option>)}
        </select>
        <input className="form-control" placeholder="Min price" value={filters.minPrice} onChange={(e) => setFilters({ ...filters, minPrice: e.target.value })} />
        <input className="form-control" placeholder="Max price" value={filters.maxPrice} onChange={(e) => setFilters({ ...filters, maxPrice: e.target.value })} />
        <select className="form-select" value={filters.sort} onChange={(e) => setFilters({ ...filters, sort: e.target.value })}>
          <option value="title,asc">Name</option>
          <option value="price,asc">Price Low</option>
          <option value="price,desc">Price High</option>
          <option value="averageRating,desc">Highest Rated</option>
          <option value="createdAt,desc">Newest</option>
        </select>
        <button className="btn btn-primary">Apply</button>
      </form>
      {loading ? <Loading /> : <BookGrid books={books} />}
    </section>
  );
}
