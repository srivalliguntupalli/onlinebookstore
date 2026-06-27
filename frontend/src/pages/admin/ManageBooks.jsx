import { useEffect, useState } from 'react';
import { createBook, deleteBook, updateBook } from '../../api/adminApi';
import { getCategories, searchBooks } from '../../api/bookApi';
import AdminNav from '../../components/admin/AdminNav.jsx';
import { currency } from '../../utils/formatters.js';

const emptyBook = { categoryId: '', title: '', author: '', isbn: '', publisher: '', price: '', discountPercent: 0, stockQuantity: 0, language: 'English', description: '', imageUrl: '', availability: 'IN_STOCK', active: true };

export default function ManageBooks() {
  const [books, setBooks] = useState([]);
  const [categories, setCategories] = useState([]);
  const [form, setForm] = useState(emptyBook);

  const load = () => Promise.all([searchBooks({ size: 100 }), getCategories()]).then(([bookResponse, categoryResponse]) => {
    setBooks(bookResponse.data.content || []);
    setCategories(categoryResponse.data);
  });

  useEffect(() => { load(); }, []);

  const submit = (event) => {
    event.preventDefault();
    const payload = { ...form, categoryId: Number(form.categoryId), price: Number(form.price), discountPercent: Number(form.discountPercent), stockQuantity: Number(form.stockQuantity) };
    const action = form.bookId ? updateBook(form.bookId, payload) : createBook(payload);
    action.then(() => { setForm(emptyBook); load(); });
  };

  return (
    <section className="container page-section">
      <AdminNav />
      <h1>Manage Books</h1>
      <form className="admin-form" onSubmit={submit}>
        <select className="form-select" value={form.categoryId} onChange={(e) => setForm({ ...form, categoryId: e.target.value })} required>
          <option value="">Category</option>
          {categories.map((category) => <option key={category.categoryId} value={category.categoryId}>{category.categoryName}</option>)}
        </select>
        {['title', 'author', 'isbn', 'publisher', 'price', 'discountPercent', 'stockQuantity', 'language', 'imageUrl'].map((field) => (
          <input key={field} className="form-control" placeholder={field} value={form[field]} onChange={(e) => setForm({ ...form, [field]: e.target.value })} required={['title', 'author', 'isbn', 'price', 'language'].includes(field)} />
        ))}
        <textarea className="form-control" placeholder="description" value={form.description} onChange={(e) => setForm({ ...form, description: e.target.value })} />
        <button className="btn btn-primary">{form.bookId ? 'Update Book' : 'Add Book'}</button>
      </form>
      <div className="data-list">
        {books.map((book) => (
          <div className="data-row" key={book.bookId}>
            <span>{book.title}</span><span>{book.author}</span><strong>{currency(book.price)}</strong>
            <button className="btn btn-outline-primary btn-sm" onClick={() => setForm(book)}>Edit</button>
            <button className="btn btn-outline-danger btn-sm" onClick={() => deleteBook(book.bookId).then(load)}>Delete</button>
          </div>
        ))}
      </div>
    </section>
  );
}
