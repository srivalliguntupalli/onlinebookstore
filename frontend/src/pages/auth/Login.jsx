import { useEffect, useState } from 'react';
import { Link, useLocation, useNavigate } from 'react-router-dom';
import { useAuth } from '../../contexts/AuthContext.jsx';

export default function Login() {
  const { isAdmin, isAuthenticated, login } = useAuth();
  const navigate = useNavigate();
  const location = useLocation();
  const [form, setForm] = useState({ email: '', password: '' });
  const [error, setError] = useState('');

  useEffect(() => {
    if (isAdmin) {
      navigate('/admin', { replace: true });
      return;
    }
    if (isAuthenticated) {
      navigate('/', { replace: true });
    }
  }, [isAdmin, isAuthenticated, navigate]);

  const submit = async (event) => {
    event.preventDefault();
    setError('');
    try {
      const loggedInUser = await login(form);
      const requestedPath = location.state?.from?.pathname;
      const isAdminUser = loggedInUser?.roles?.includes('ROLE_ADMIN');
      navigate(isAdminUser ? '/admin' : requestedPath || '/', { replace: true });
    } catch {
      setError('Invalid email or password');
    }
  };

  return (
    <section className="container page-section auth-page">
      <form className="auth-card" onSubmit={submit}>
        <p className="section-kicker">Welcome back</p>
        <h1>Login to your account</h1>
        {error && <div className="alert alert-danger">{error}</div>}
        <label>Email<input className="form-control" type="email" value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} required /></label>
        <label>Password<input className="form-control" type="password" value={form.password} onChange={(e) => setForm({ ...form, password: e.target.value })} required /></label>
        <button className="btn btn-primary w-100">Login</button>
        <div className="auth-links"><Link to="/forgot-password">Forgot password?</Link><Link to="/register">Create account</Link></div>
      </form>
    </section>
  );
}
