import { useState } from 'react';
import { Bot, Send, Sparkles } from 'lucide-react';
import { Link } from 'react-router-dom';
import { recommendBooks } from '../../api/assistantApi.js';
import { currency } from '../../utils/formatters.js';

export default function PreferenceAssistant() {
  const [preference, setPreference] = useState('');
  const [loading, setLoading] = useState(false);
  const [result, setResult] = useState(null);
  const [error, setError] = useState('');

  const submit = async (event) => {
    event.preventDefault();
    setError('');
    if (!preference.trim()) {
      setError('Tell the assistant what kind of book you want.');
      return;
    }
    setLoading(true);
    try {
      const response = await recommendBooks(preference.trim());
      setResult(response.data);
    } catch (err) {
      setError(err.response?.data?.message || 'Assistant could not recommend books right now.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <section className="container section-block assistant-section">
      <div className="assistant-panel">
        <div className="assistant-intro">
          <p className="section-kicker"><Sparkles size={15} /> Preference assistant</p>
          <h2>Tell us what you want to read</h2>
          <p className="muted-text">Ask for a mood, genre, budget, author style, exam goal, age group, or gift idea.</p>
        </div>
        <form className="assistant-form" onSubmit={submit}>
          <textarea
            className="form-control"
            rows="3"
            value={preference}
            onChange={(event) => setPreference(event.target.value)}
            placeholder="Example: I want an exciting fantasy book under 500 with strong reviews"
          />
          <button className="btn btn-accent" disabled={loading}>
            <Send size={17} /> {loading ? 'Thinking...' : 'Find Books'}
          </button>
        </form>
        {error && <div className="alert alert-danger mb-0">{error}</div>}
        {result && (
          <div className="assistant-results">
            <div className="assistant-message">
              <Bot size={18} />
              <span>{result.message}</span>
            </div>
            <div className="assistant-book-grid">
              {result.recommendations?.map((book) => (
                <Link className="assistant-book" to={`/books/${book.bookId}`} key={book.bookId}>
                  <img src={book.imageUrl || `https://picsum.photos/seed/book-${book.bookId}/160/220`} alt={book.title} />
                  <div>
                    <strong>{book.title}</strong>
                    <span>{book.author}</span>
                    <span>{book.categoryName} | {currency(book.discountedPrice || book.price)}</span>
                    <p>{book.reason}</p>
                  </div>
                </Link>
              ))}
            </div>
          </div>
        )}
      </div>
    </section>
  );
}
