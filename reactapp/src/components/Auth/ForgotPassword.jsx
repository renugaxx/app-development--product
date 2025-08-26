
import React, { useState } from 'react';
import { requestPasswordReset } from '../../utils/api'; // adjust path if api.js is elsewhere

export default function ForgotPassword() {
  const [email, setEmail] = useState('');
  const [msg, setMsg] = useState('');

  const submit = async (e) => {
    e.preventDefault();
    try {
      const res = await requestPasswordReset(email);
      setMsg(res.data); // axios response body is in res.data
    } catch (err) {
      setMsg(err.response?.data || 'Something went wrong');
    }
  };

  return (
    <form onSubmit={submit} className="card">
      <h3>Forgot Password</h3>
      <input 
        type="email"
        value={email} 
        onChange={e => setEmail(e.target.value)} 
        placeholder="Email"
        required
      />
      <button type="submit">Send OTP</button>
      {msg && <p>{msg}</p>}
    </form>
  );
}
