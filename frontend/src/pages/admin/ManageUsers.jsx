import { useEffect, useState } from 'react';
import { getUsers, setUserEnabled } from '../../api/adminApi';
import AdminNav from '../../components/admin/AdminNav.jsx';

export default function ManageUsers() {
  const [users, setUsers] = useState([]);
  const load = () => getUsers().then((response) => setUsers(response.data.content || []));
  useEffect(() => { load(); }, []);

  return (
    <section className="container page-section">
      <AdminNav />
      <h1>Manage Users</h1>
      <div className="data-list">
        {users.map((user) => (
          <div className="data-row" key={user.userId}>
            <span>{user.fullName}</span><span>{user.email}</span><span>{user.enabled ? 'Enabled' : 'Disabled'}</span>
            <button className="btn btn-outline-primary btn-sm" onClick={() => setUserEnabled(user.userId, !user.enabled).then(load)}>
              {user.enabled ? 'Disable' : 'Enable'}
            </button>
          </div>
        ))}
      </div>
    </section>
  );
}
