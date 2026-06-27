import { BookOpen, ClipboardList, Heart, LayoutDashboard, LogOut, Search, ShoppingCart, User, Users } from 'lucide-react';
import { Link, NavLink, useNavigate } from 'react-router-dom';
import { useAuth } from '../../contexts/AuthContext.jsx';
import { useCart } from '../../contexts/CartContext.jsx';

export default function Navbar() {
  const { user, isAuthenticated, isAdmin, logout } = useAuth();
  const { itemCount } = useCart();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/');
  };

  return (
    <nav className={`navbar navbar-expand-lg navbar-dark app-navbar sticky-top ${isAdmin ? 'admin-navbar' : ''}`}>
      <div className="container">
        <Link className="navbar-brand d-flex align-items-center gap-2" to={isAdmin ? '/admin' : '/'}>
          <BookOpen size={24} />
          {isAdmin ? 'ChapterLane Admin' : 'ChapterLane'}
        </Link>
        <button className="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-label="Toggle navigation">
          <span className="navbar-toggler-icon" />
        </button>
        <div className="collapse navbar-collapse" id="navbarNav">
          <ul className="navbar-nav me-auto">
            {isAdmin ? (
              <>
                <li className="nav-item"><NavLink className="nav-link icon-link" to="/admin"><LayoutDashboard size={17} /> Dashboard</NavLink></li>
                <li className="nav-item"><NavLink className="nav-link icon-link" to="/admin/orders"><ClipboardList size={17} /> Orders</NavLink></li>
                <li className="nav-item"><NavLink className="nav-link icon-link" to="/admin/books"><BookOpen size={17} /> Books</NavLink></li>
                <li className="nav-item"><NavLink className="nav-link icon-link" to="/admin/users"><Users size={17} /> Users</NavLink></li>
              </>
            ) : (
              <>
                <li className="nav-item"><NavLink className="nav-link" to="/books">Books</NavLink></li>
                <li className="nav-item"><NavLink className="nav-link" to="/about">About</NavLink></li>
                <li className="nav-item"><NavLink className="nav-link" to="/contact">Contact</NavLink></li>
              </>
            )}
          </ul>
          {!isAdmin && (
            <form className="d-flex navbar-search" onSubmit={(event) => {
              event.preventDefault();
              const keyword = new FormData(event.currentTarget).get('keyword');
              navigate(`/search?keyword=${encodeURIComponent(keyword || '')}`);
            }}>
              <input name="keyword" className="form-control" placeholder="Search title, author, ISBN" />
              <button className="btn btn-accent" type="submit" aria-label="Search"><Search size={18} /></button>
            </form>
          )}
          {isAdmin && <div className="admin-mode-label">Administrator Mode</div>}
          <ul className="navbar-nav ms-lg-3 align-items-lg-center">
            {isAuthenticated && (
              <>
                {!isAdmin && (
                  <>
                    <li className="nav-item"><NavLink className="nav-link icon-link" to="/wishlist"><Heart size={18} /></NavLink></li>
                    <li className="nav-item">
                      <NavLink className="nav-link icon-link position-relative" to="/cart">
                        <ShoppingCart size={18} />
                        {itemCount > 0 && <span className="cart-badge">{itemCount}</span>}
                      </NavLink>
                    </li>
                    <li className="nav-item"><NavLink className="nav-link icon-link user-chip" to="/profile"><User size={18} /> <span>{user?.fullName}</span></NavLink></li>
                  </>
                )}
                {isAdmin && <li className="nav-item"><NavLink className="btn btn-accent btn-sm" to="/admin"><LayoutDashboard size={16} /> Admin Dashboard</NavLink></li>}
                <li className="nav-item">
                  <button className="btn btn-outline-light btn-sm d-flex align-items-center gap-2" onClick={handleLogout}><LogOut size={16} /> Logout</button>
                </li>
              </>
            )}
            {!isAuthenticated && (
              <>
                <li className="nav-item"><NavLink className="nav-link" to="/login">Login</NavLink></li>
                <li className="nav-item"><NavLink className="btn btn-accent btn-sm" to="/register">Create Account</NavLink></li>
              </>
            )}
          </ul>
        </div>
      </div>
    </nav>
  );
}
