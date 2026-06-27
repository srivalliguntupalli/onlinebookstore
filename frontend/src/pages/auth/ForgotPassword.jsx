import { useState } from 'react';
import { forgotPassword } from '../../api/authApi';

export default function ForgotPassword() {
  const [email, setEmail] = useState('');
  const [message, setMessage] = useState('');

  const submit = async (event) => {
    event.preventDefault();
    const response = await forgotPassword({ email });
    setMessage(response.data.message);
  };

  return (
    <section className="container page-section auth-page">
      <form className="auth-card" onSubmit={submit}>
        <h1>Forgot Password</h1>
        {message && <div className="alert alert-success">{message}</div>}
        <label>Email<input className="form-control" type="email" value={email} onChange={(e) => setEmail(e.target.value)} required /></label>
        <button className="btn btn-primary w-100">Request Reset</button>
      </form>
    </section>
  );
}
