import React from 'react';
import { Link, useLocation, useNavigate } from 'react-router-dom';
import './Navbar.css';
import NotificationBell from './NotificationBell'; // 👈 import bell

function Navbar() {
  const { pathname } = useLocation();
  const navigate = useNavigate();
  const isAuth = localStorage.getItem('auth') === 'true';

  const handleLogout = () => {
    localStorage.removeItem('auth'); // clear login
    navigate('/login');              // redirect to login
  };

  return (
    <header className="nav-root">
      <div className="nav-inner">
        <div className="brand">Product Management System</div>
        
        <nav>
          <ul className="nav-links">
            <li className={pathname === '/' ? 'active' : ''}>
              <Link to="/">Home</Link>
            </li>
            <li className={pathname === '/add' ? 'active' : ''}>
              <Link to="/add">Add Product</Link>
            </li>
            <li className={pathname === '/view' ? 'active' : ''}>
              <Link to="/view">View Products</Link>
            </li>
            <li className={pathname === '/analytics' ? 'active' : ''}>
              <Link to="/analytics">Analytics</Link>
            </li>
            <li className={pathname === '/inventory' ? 'active' : ''}>
              <Link to="/inventory">Inventory</Link>
            </li>

            {/* Show Login if not logged in, else show Logout */}
            {!isAuth ? (
              <li className={pathname === '/login' ? 'active' : ''}>
                <Link to="/login">Login</Link>
              </li>
            ) : (
              <li>
                <button onClick={handleLogout} className="logout-btn">
                  Logout
                </button>
              </li>
            )}
          </ul>
        </nav>

        {/* 🔔 Notification Bell aligned right */}
        <NotificationBell />
      </div>
      <div className="nav-glow" aria-hidden />
    </header>
  );
}

export default Navbar;
