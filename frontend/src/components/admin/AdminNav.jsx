import { NavLink } from 'react-router-dom';

export default function AdminNav() {
  return (
    <div className="admin-nav">
      <NavLink to="/admin">Dashboard</NavLink>
      <NavLink to="/admin/books">Books</NavLink>
      <NavLink to="/admin/categories">Categories</NavLink>
      <NavLink to="/admin/users">Users</NavLink>
      <NavLink to="/admin/orders">Orders</NavLink>
    </div>
  );
}
