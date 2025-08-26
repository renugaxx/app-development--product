
import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import './Login.css';
import { loginUser } from '../../utils/api'; // adjust path
import "./Login.css";

function Login() {
  const [usernameOrEmail, setUsernameOrEmail] = useState('');
  const [password, setPassword] = useState('');
  const [role, setRole] = useState('USER');
  const [error, setError] = useState('');
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const { data } = await loginUser({ usernameOrEmail, password, role });

      // Save user info in localStorage
      localStorage.setItem('auth', 'true');
      localStorage.setItem('role', data.role);
      localStorage.setItem('user', JSON.stringify(data));

      navigate('/home'); // redirect after login
    } catch (err) {
      console.error(err);
      setError('Invalid credentials or role');
    }
  };

  return (
    <div className="login-container">
      <h2>Login</h2>
      <form onSubmit={handleSubmit}>
        <label>Username or Email:</label>
        <input
          type="text"
          value={usernameOrEmail}
          onChange={(e) => { setUsernameOrEmail(e.target.value); setError(''); }}
        />

        <label>Password:</label>
        <input
          type="password"
          value={password}
          onChange={(e) => { setPassword(e.target.value); setError(''); }}
        />

        <label>Role:</label>
        <select value={role} onChange={(e) => setRole(e.target.value)}>
          <option value="USER">USER</option>
          <option value="ADMIN">ADMIN</option>
        </select>

        {error && <p className="error">{error}</p>}

        <button type="submit">Login</button>
      </form>

      <div className="links">
        <p className="signup-link">
          Don't have an account? <Link to="/signup">Sign Up</Link>
        </p>
        <p className="forgot-link">
          <Link to="/forgot-password">Forgot Password?</Link>
        </p>
      </div>
    </div>
  );
}

export default Login;
