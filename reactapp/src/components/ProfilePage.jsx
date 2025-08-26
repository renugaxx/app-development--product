
import React, { useState, useEffect } from "react";
import { updateProfile, uploadAvatar } from "../utils/api";
import "bootstrap/dist/css/bootstrap.min.css";

export default function ProfilePage() {
  const [user, setUser] = useState(
    JSON.parse(localStorage.getItem("user") || "{}")
  );
  const [form, setForm] = useState({
    name: user.name || "Guest User",
    phone: user.phone || "",
    address: user.address || "",
  });
  const [file, setFile] = useState(null);
  const [preview, setPreview] = useState(
    user.avatarPath || "https://via.placeholder.com/150"
  );

  useEffect(() => {
    localStorage.setItem("user", JSON.stringify(user));
  }, [user]);

  const save = async (e) => {
    e.preventDefault();
    try {
      const { data: updated } = await updateProfile(user.userId, form);
      setUser(updated);
      alert("Profile saved successfully!");
    } catch (err) {
      console.error(err);
      alert("Failed to save profile");
    }
  };

  const upload = async () => {
    if (!file) return;
    try {
      await uploadAvatar(user.userId, file);
      setPreview(URL.createObjectURL(file));
      alert("Avatar uploaded successfully!");
    } catch (err) {
      console.error(err);
      alert("Failed to upload avatar");
    }
  };

  return (
    <div
      className="min-vh-100 d-flex align-items-center justify-content-center text-white"
      style={{
        backgroundImage:
          "linear-gradient(rgba(0,0,0,0.6), rgba(0,0,0,0.6)), url('https://images.unsplash.com/photo-1542838132-92c53300491e')",
        backgroundSize: "cover",
        backgroundPosition: "center",
      }}
    >
      <div className="container">
        <div className="row justify-content-center">
          {/* Profile Card */}
          <div className="col-md-4">
            <div className="card shadow-lg">
              <div className="card-body text-center">
                <img
                  src={preview}
                  alt="avatar"
                  className="rounded-circle mb-3"
                  style={{ width: "120px", height: "120px", objectFit: "cover" }}
                />
                <h4 className="card-title">{form.name}</h4>
                <p className="text-muted">{user.email || "user@demo.com"}</p>
                <p className="text-muted">{form.phone || "No phone"}</p>
                <p className="text-muted">{form.address || "No address"}</p>

                <div className="mt-3">
                  <input
                    type="file"
                    className="form-control mb-2"
                    onChange={(e) => setFile(e.target.files[0])}
                  />
                  <button
                    className="btn btn-sm btn-primary"
                    onClick={upload}
                  >
                    Upload Avatar
                  </button>
                </div>
              </div>
            </div>
          </div>

          {/* Edit Form */}
          <div className="col-md-6">
            <div className="card shadow-lg">
              <div className="card-body">
                <h3 className="mb-4">Edit Profile</h3>
                <form onSubmit={save}>
                  <div className="mb-3">
                    <input
                      type="text"
                      value={form.name}
                      onChange={(e) => setForm({ ...form, name: e.target.value })}
                      placeholder="Full Name"
                      className="form-control"
                    />
                  </div>
                  <div className="mb-3">
                    <input
                      type="text"
                      value={form.phone}
                      onChange={(e) =>
                        setForm({ ...form, phone: e.target.value })
                      }
                      placeholder="Phone"
                      className="form-control"
                    />
                  </div>
                  <div className="mb-3">
                    <input
                      type="text"
                      value={form.address}
                      onChange={(e) =>
                        setForm({ ...form, address: e.target.value })
                      }
                      placeholder="Address"
                      className="form-control"
                    />
                  </div>
                  <button type="submit" className="btn btn-success w-100">
                    Save Profile
                  </button>
                </form>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
