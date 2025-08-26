
import React, { useState } from 'react';
import { resetPassword } from '../../utils/api'; // adjust the path to your api.js

export default function ResetPassword() {
  const [email, setEmail] = useState('');
  const [otp, setOtp] = useState('');
  const [newPassword, setNewPassword] = useState('');
  const [msg, setMsg] = useState('');

  const submit = async (e) => {
    e.preventDefault();
    try {
      const res = await resetPassword({ email, otp, newPassword });
      setMsg(res.data); // axios returns response in res.data
    } catch (err) {
      setMsg(err.response?.data || 'Something went wrong');
    }
  };

  return (
    <form onSubmit={submit} className="card">
      <h3>Reset Password</h3>
      <input
        type="email"
        value={email}
        onChange={e => setEmail(e.target.value)}
        placeholder="Email"
        required
      />
      <input
        type="text"
        value={otp}
        onChange={e => setOtp(e.target.value)}
        placeholder="OTP (6 digits)"
        required
      />
      <input
        type="password"
        value={newPassword}
        onChange={e => setNewPassword(e.target.value)}
        placeholder="New Password"
        required
      />
      <button type="submit">Reset</button>
      {msg && <p>{msg}</p>}
    </form>
  );
}
