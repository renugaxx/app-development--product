import React from "react";
import { useNavigate } from "react-router-dom";
import "./Launch.css";

const Launch = () => {
  const navigate = useNavigate();

  const handleLogin = () => {
    navigate("/login");
  };

  const handleSignUp = () => {
    navigate("/signup");
  };

  return (
    <div className="launch-bg">
      <div className="launch-card">
        <h1>Manage Your Products with Style</h1>
        <p>
          Collaborate smarter, track progress seamlessly, and launch products
          faster.
        </p>
        <div className="launch-btns">
          <button className="launch-btn" onClick={handleLogin}>
            Login
          </button>
          <button className="launch-btn signup" onClick={handleSignUp}>
            Sign Up
          </button>
        </div>
      </div>
    </div>
  );
};

export default Launch;
