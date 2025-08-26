import React, { useState } from "react";

function SupplierManager() {
  const [supplier, setSupplier] = useState({ name: "", contact_person: "", email: "", phone_number: "" });

  const handleChange = (e) => {
    setSupplier({ ...supplier, [e.target.name]: e.target.value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    console.log("Supplier:", supplier);
  };

  return (
    <div className="supplier-container">
      <h2>Supplier Management</h2>
      <form onSubmit={handleSubmit}>
        <input name="name" placeholder="Name" onChange={handleChange} />
        <input name="contact_person" placeholder="Contact Person" onChange={handleChange} />
        <input name="email" placeholder="Email" onChange={handleChange} />
        <input name="phone_number" placeholder="Phone" onChange={handleChange} />
        <button type="submit">Save</button>
      </form>
    </div>
  );
}
export default SupplierManager;
