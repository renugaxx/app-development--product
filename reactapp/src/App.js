
import React from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate, useLocation } from 'react-router-dom';

// Core pages
import Home from './components/Home';
import AddProduct from './components/inventory/products/AddProduct';
import ViewProduct from './components/ViewProduct';

// Auth
import Login from './components/Auth/Login';
import Signup from './components/Auth/Signup';
import ForgotPassword from './components/Auth/ForgotPassword';
import ResetPassword from './components/Auth/ResetPassword';

// Layout
import Navbar from './components/Navbar';
import Footer from './components/Footer';
import ProfilePage from './components/ProfilePage';
// Dashboard & Features
import InventoryDashboard from './components/inventory/InventoryManager';
import SalesTrendChart from './components/analytics/SalesTrendChart';
import Analytics from "./components/Analytics";
import Launch from './components/Launch';

// ✅ ProtectedRoute inline
function ProtectedRoute({ isAuth, children }) {
  if (!isAuth) {
    return <Navigate to="/login" replace />;
  }
  return children;
}

function AppLayout() {
  const isAuth = localStorage.getItem('auth') === 'true';
  const location = useLocation();

  // Hide layout on auth pages
  const hideLayout = ["/login", "/signup", "/forgot-password", "/reset-password"].includes(location.pathname);

  return (
    <div className="app-shell">
      {!hideLayout && <Navbar />}
      <main className="page-wrap">
        <Routes>
          {/* 🔐 Auth Routes */}
          <Route path="/login" element={<Login />} />
          <Route path="/signup" element={<Signup />} />
          <Route path="/forgot-password" element={<ForgotPassword />} />
          <Route path="/reset-password" element={<ResetPassword />} />
         
          <Route path="/" element={<Launch />} />
          {/* 🔐 Public but profile-related */}
          <Route path="/profile" element={<ProtectedRoute isAuth={isAuth}><ProfilePage /></ProtectedRoute>} />

          {/* ✅ Protected Routes */}
          <Route path="/home" element={<ProtectedRoute isAuth={isAuth}><Home /></ProtectedRoute>} />
          <Route path="/add" element={<ProtectedRoute isAuth={isAuth}><AddProduct /></ProtectedRoute>} />
          <Route path="/view" element={<ProtectedRoute isAuth={isAuth}><ViewProduct /></ProtectedRoute>} />
          <Route path="/inventory" element={<ProtectedRoute isAuth={isAuth}><InventoryDashboard /></ProtectedRoute>} />
          
          {/* ✅ Analytics (use ONE route only) */}
          <Route path="/analytics" element={<ProtectedRoute isAuth={isAuth}><Analytics /></ProtectedRoute>} />
          <Route path="/sales-trend" element={<ProtectedRoute isAuth={isAuth}><SalesTrendChart /></ProtectedRoute>} />
          {/* Fallback */}
          <Route path="*" element={<Navigate to={isAuth ? "/" : "/login"} />} />
        </Routes>
      </main>
      {!hideLayout && <Footer />}
    </div>
  );
}

export default function App() {
  return (
    <Router>
      <AppLayout />
    </Router>
  );
}
