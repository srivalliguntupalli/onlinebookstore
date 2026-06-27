import { useEffect, useState } from 'react';
import { ArrowRight, PackageCheck, ShieldCheck, Sparkles, Truck } from 'lucide-react';
import { Link, Navigate } from 'react-router-dom';
import { getFeaturedBooks, getNewestBooks } from '../api/bookApi';
import BookGrid from '../components/books/BookGrid.jsx';
import PreferenceAssistant from '../components/books/PreferenceAssistant.jsx';
import Loading from '../components/common/Loading.jsx';
import { useAuth } from '../contexts/AuthContext.jsx';

export default function Home() {
  const [featured, setFeatured] = useState([]);
  const [newest, setNewest] = useState([]);
  const [loading, setLoading] = useState(true);
  const { isAuthenticated, isAdmin, user } = useAuth();

  useEffect(() => {
    Promise.all([getFeaturedBooks(), getNewestBooks()])
      .then(([featuredResponse, newestResponse]) => {
        setFeatured(featuredResponse.data);
        setNewest(newestResponse.data);
      })
      .finally(() => setLoading(false));
  }, []);

  if (isAdmin) return <Navigate to="/admin" replace />;
  if (loading) return <Loading />;

  return (
    <>
      <section className="hero-section">
        <div className="container hero-content">
          <div className="hero-copy-panel">
            <p className="eyebrow"><Sparkles size={16} /> Curated books for every reader</p>
            <h1>{isAuthenticated ? `Welcome back${user?.fullName ? `, ${user.fullName.split(' ')[0]}` : ''}` : 'Find your next favorite book'}</h1>
            <p className="hero-copy">Explore real bestsellers, reader favorites, fresh arrivals, and collectible editions with fast checkout and saved wishlists.</p>
            <div className="hero-actions">
              <Link className="btn btn-accent" to="/books">Browse Books <ArrowRight size={18} /></Link>
              {isAuthenticated ? (
                <Link className="btn btn-outline-light" to="/orders">My Orders</Link>
              ) : (
                <Link className="btn btn-outline-light" to="/register">Create Account</Link>
              )}
            </div>
          </div>
          <div className="hero-feature-panel" aria-label="Store highlights">
            <div>
              <strong>100+</strong>
              <span>Real catalog titles</span>
            </div>
            <div>
              <strong>4.8</strong>
              <span>Reader-loved picks</span>
            </div>
            <div>
              <strong>24h</strong>
              <span>Order tracking</span>
            </div>
          </div>
        </div>
      </section>
      <section className="store-strip" aria-label="Bookstore services">
        <div className="container store-strip-grid">
          <div><PackageCheck size={20} /><span>Fresh arrivals every week</span></div>
          <div><Truck size={20} /><span>Fast checkout and delivery flow</span></div>
          <div><ShieldCheck size={20} /><span>Secure account and order history</span></div>
        </div>
      </section>
      <PreferenceAssistant />
      <section className="container section-block">
        <div className="section-heading">
          <div>
            <p className="section-kicker">Handpicked</p>
            <h2>Featured Books</h2>
          </div>
          <Link className="section-link" to="/books">View all <ArrowRight size={16} /></Link>
        </div>
        <BookGrid books={featured} />
      </section>
      <section className="container section-block">
        <div className="section-heading">
          <div>
            <p className="section-kicker">Recently added</p>
            <h2>Newest Arrivals</h2>
          </div>
          <Link className="section-link" to="/search?sort=createdAt,desc">View newest <ArrowRight size={16} /></Link>
        </div>
        <BookGrid books={newest} />
      </section>
    </>
  );
}
