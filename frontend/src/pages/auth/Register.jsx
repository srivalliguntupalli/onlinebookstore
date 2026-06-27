import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../../contexts/AuthContext.jsx';
import { isEmail } from '../../utils/validators.js';

export default function Register() {
  const { register } = useAuth();
  const navigate = useNavigate();
  const [form, setForm] = useState({ fullName: '', email: '', phoneNumber: '', password: '' });
  const [error, setError] = useState('');

  const submit = async (event) => {
    event.preventDefault();
    setError('');
    const payload = { ...form, email: form.email.trim().toLowerCase() };
    if (!isEmail(payload.email)) {
      setError('Enter a valid email address.');
      return;
    }
    try {
      await register(payload);
      navigate('/');
    } catch (err) {
      const message = err.response?.data?.validationErrors?.email || err.response?.data?.message || 'Registration failed';
      setError(message);
    }
  };

  return (
    <section className="container page-section auth-page">
      <form className="auth-card" onSubmit={submit}>
        <p className="section-kicker">Join the store</p>
        <h1>Create your account</h1>
        {error && <div className="alert alert-danger">{error}</div>}
        <label>Full Name<input className="form-control" value={form.fullName} onChange={(e) => setForm({ ...form, fullName: e.target.value })} required /></label>
        <label>Email<input className="form-control" type="email" inputMode="email" autoComplete="email" value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} required /></label>
        <label>Phone<input className="form-control" value={form.phoneNumber} onChange={(e) => setForm({ ...form, phoneNumber: e.target.value })} /></label>
        <label>Password<input className="form-control" type="password" value={form.password} onChange={(e) => setForm({ ...form, password: e.target.value })} required minLength="8" /></label>
        <button className="btn btn-primary w-100">Create Account</button>
        <div className="auth-links"><Link to="/login">Already have an account?</Link></div>
      </form>
    </section>
  );
}
