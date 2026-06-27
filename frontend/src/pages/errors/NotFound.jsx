import { Link } from 'react-router-dom';

export default function NotFound() {
  return (
    <section className="container page-section narrow-page">
      <h1>404</h1>
      <p>The page you are looking for does not exist.</p>
      <Link className="btn btn-primary" to="/">Go Home</Link>
    </section>
  );
}
