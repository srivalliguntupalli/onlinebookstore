import { useState } from 'react';
import { changePassword, updateProfile } from '../../api/authApi';
import { useAuth } from '../../contexts/AuthContext.jsx';

export default function Profile() {
  const { user, setUser } = useAuth();
  const [profile, setProfile] = useState({ fullName: user?.fullName || '', phoneNumber: user?.phoneNumber || '' });
  const [password, setPassword] = useState({ currentPassword: '', newPassword: '' });
  const [message, setMessage] = useState('');

  return (
    <section className="container page-section profile-layout">
      <form className="app-form" onSubmit={(event) => {
        event.preventDefault();
        updateProfile(profile).then((response) => {
          setUser(response.data);
          localStorage.setItem('bookstore_user', JSON.stringify(response.data));
          setMessage('Profile updated');
        });
      }}>
        <h1>Profile</h1>
        {message && <div className="alert alert-success">{message}</div>}
        <label>Full Name<input className="form-control" value={profile.fullName} onChange={(e) => setProfile({ ...profile, fullName: e.target.value })} /></label>
        <label>Phone<input className="form-control" value={profile.phoneNumber || ''} onChange={(e) => setProfile({ ...profile, phoneNumber: e.target.value })} /></label>
        <button className="btn btn-primary">Save Profile</button>
      </form>
      <form className="app-form" onSubmit={(event) => {
        event.preventDefault();
        changePassword(password).then(() => setMessage('Password changed'));
      }}>
        <h2>Change Password</h2>
        <label>Current Password<input className="form-control" type="password" value={password.currentPassword} onChange={(e) => setPassword({ ...password, currentPassword: e.target.value })} /></label>
        <label>New Password<input className="form-control" type="password" value={password.newPassword} onChange={(e) => setPassword({ ...password, newPassword: e.target.value })} /></label>
        <button className="btn btn-outline-primary">Change Password</button>
      </form>
    </section>
  );
}
