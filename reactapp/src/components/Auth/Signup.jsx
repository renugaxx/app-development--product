import React, { useState } from 'react';
import './Signup.css';
import { signupUser } from '../../utils/api';

function Signup() {
  const [name, setName] = useState('');
  const [username, setUsername] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [phone, setPhone] = useState('');
  const [role, setRole] = useState('USER'); // default role
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();

    // Validation
    if (!name || !username || !email || !password || !phone) {
      setError('All fields are required');
      setSuccess('');
      return;
    }
    if (!email.endsWith('@gmail.com')) {
      setError('Please use a valid Gmail address');
      setSuccess('');
      return;
    }
    if (!/^\d{10}$/.test(phone)) {
      setError('Phone number must be 10 digits');
      setSuccess('');
      return;
    }

    try {
      const newUser = { name, username, email, passwordHash: password, phone, role };

      const res = await signupUser(newUser);

      if (res.status === 200 || res.status === 201) {
        setSuccess('Signup successful! You can now login.');
        setError('');

        // Clear form
        setName('');
        setUsername('');
        setEmail('');
        setPassword('');
        setPhone('');
      }
    } catch (err) {
      console.error(err);
      setError('Signup failed. Email or username might already exist.');
      setSuccess('');
    }
  };

  return (
    <div className="signup-bg">
      <div className="signup-container">
        <h2>Signup</h2>
        <form onSubmit={handleSubmit}>
          <label>Name:</label>
          <input type="text" value={name} onChange={e => { setName(e.target.value); setError(''); }} />

          <label>Username:</label>
          <input type="text" value={username} onChange={e => { setUsername(e.target.value); setError(''); }} />

          <label>Email (Gmail):</label>
          <input type="email" value={email} onChange={e => { setEmail(e.target.value); setError(''); }} />

          <label>Password:</label>
          <input type="password" value={password} onChange={e => { setPassword(e.target.value); setError(''); }} />

          <label>Phone Number:</label>
          <input type="text" value={phone} onChange={e => { setPhone(e.target.value); setError(''); }} />

          <label>Role:</label>
          <select value={role} onChange={e => setRole(e.target.value)}>
            <option value="USER">USER</option>
            <option value="ADMIN">ADMIN</option>
          </select>

          {error && <p className="error">{error}</p>}
          {success && <p className="success">{success}</p>}

          <button type="submit">Signup</button>
        </form>
      </div>
    </div>
  );
}

export default Signup;
