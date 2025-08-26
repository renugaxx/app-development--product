
import React, { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import "./Home.css";

function Home() {
  const navigate = useNavigate();
  const [searchTerm, setSearchTerm] = useState("");

  const features = [
    { name: "Add Product", path: "/add", desc: "Seamlessly add new items" },
    { name: "View Products", path: "/view", desc: "Browse product list" },
    { name: "Inventory Dashboard", path: "/inventory", desc: "Monitor stock & trends" },
    { name: "Analytics", path: "/analytics", desc: "Gain insightful reports" },
    { name: "Profile", path: "/profile", desc: "Manage your account settings" },
  ];

  const quickLinks = [
    { name: "Support", path: "/support" },
    { name: "Settings", path: "/settings" },
    { name: "Logout", path: "/logout" },
  ];

  // Filter features by search term
  const filteredFeatures = features.filter(feature =>
    feature.name.toLowerCase().includes(searchTerm.toLowerCase())
  );

  return (
    <div className="home-page">
      {/* Hero Section */}
      <section className="home">
        <div className="hero-card glass">
          <h1>Welcome to the Product Management System</h1>
          <p>
            Manage your products effectively — add, view, and maintain product
            records with ease.
          </p>

          {/* Search input added */}
          <input
            type="search"
            placeholder="Search features..."
            value={searchTerm}
            onChange={e => setSearchTerm(e.target.value)}
            className="search-input"
          />
        </div>

        {/* Feature Cards */}
        <div className="features-container">
          <h2>Product features</h2>
          <div className="features-grid">
            {filteredFeatures.map((feature) => (
              <div
                key={feature.name}
                className="feature-card"
                onClick={() => navigate(feature.path)}
                role="button"
                tabIndex={0}
                onKeyPress={e => e.key === 'Enter' && navigate(feature.path)}
              >
                <h3>{feature.name}</h3>
                <p className="feature-desc">{feature.desc}</p>
              </div>
            ))}
          </div>

          {/* Quick Links Section added */}
          <div className="quick-links">
            <h3>Quick Links</h3>
            <ul>
              {quickLinks.map(link => (
                <li key={link.name}>
                  <Link to={link.path} className="quick-link">
                    {link.name}
                  </Link>
                </li>
              ))}
            </ul>
          </div>
        </div>
      </section>

      {/* Footer */}
      <footer className="home-footer">
        <p>&copy; 2025 Product Management System. All rights reserved.</p>
      </footer>
    </div>
  );
}

export default Home;
