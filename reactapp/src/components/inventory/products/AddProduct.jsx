
import React, { useState } from 'react';
import '../../Form.css'; 

function AddProduct() {
  const [formData, setFormData] = useState({
    productName: '',
    productCategory: '',
    supplierPhone: '',
    manufactureDate: '',
    productType: '',
    lastSuppliedTo: ''
  });
  const [errors, setErrors] = useState({});

  const validate = () => {
    const e = {};
    if (!formData.productName) e.productName = 'Product name is required';
    if (!formData.productCategory) e.productCategory = 'Category is required';
    if (!formData.supplierPhone) e.supplierPhone = 'Supplier phone is required';
    if (!formData.manufactureDate) e.manufactureDate = 'Manufacture date is required';
    if (!formData.productType) e.productType = 'Product type is required';
    if (!formData.lastSuppliedTo) e.lastSuppliedTo = 'Last supplied to is required';
    return e;
  };

  const handleSubmit = async (ev) => {
    ev.preventDefault();
    const e = validate();
    setErrors(e);
    if (Object.keys(e).length) return;

    try {
      await fetch('http://localhost:8080/products/add', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify(formData)
});

      // playful success toast
      const toast = document.createElement('div');
      toast.className = 'toast';
      toast.textContent = 'Product added successfully!';
      document.body.appendChild(toast);
      setTimeout(() => toast.remove(), 1800);

      setFormData({
        productName: '',
        productCategory: '',
        supplierPhone: '',
        manufactureDate: '',
        productType: '',
        lastSuppliedTo: '',
        stock: 0 
      });
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <section className="form-wrap">
      <h2 className="page-title">Add New Product</h2>
      <form className="form-card glass" onSubmit={handleSubmit} noValidate>
        <div className="field">
          <label htmlFor="name">Product Name:</label>
          <input id="name" type="text"
            value={formData.productName}
            onChange={(e) => setFormData({ ...formData, productName: e.target.value })}/>
          {errors.productName && <span className="err">{errors.productName}</span>}
        </div>

        <div className="field">
          <label htmlFor="cat">Product Category:</label>
          <input id="cat" type="text"
            value={formData.productCategory}
            onChange={(e) => setFormData({ ...formData, productCategory: e.target.value })}/>
          {errors.productCategory && <span className="err">{errors.productCategory}</span>}
        </div>
          <div className="field">
  <label htmlFor="stock">Stock:</label>
  <input id="stock" type="number"
    value={formData.stock || ""}
    onChange={(e) => setFormData({ ...formData, stock: e.target.value })}/>
</div>

        <div className="field">
          <label htmlFor="phone">Supplier Phone:</label>
          <input id="phone" type="text"
            value={formData.supplierPhone}
            onChange={(e) => setFormData({ ...formData, supplierPhone: e.target.value })}/>
          {errors.supplierPhone && <span className="err">{errors.supplierPhone}</span>}
        </div>

        <div className="field">
          <label htmlFor="date">Manufacture Date:</label>
          <input id="date" type="date"
            value={formData.manufactureDate}
            onChange={(e) => setFormData({ ...formData, manufactureDate: e.target.value })}/>
          {errors.manufactureDate && <span className="err">{errors.manufactureDate}</span>}
        </div>

        <div className="field">
          <label htmlFor="type">Product Type:</label>
          <select id="type"
            value={formData.productType}
            onChange={(e) => setFormData({ ...formData, productType: e.target.value })}>
            <option value="">Select a product type</option>
            <option value="Raw Material">Raw Material</option>
            <option value="Finished Goods">Finished Goods</option>
            <option value="Consumable">Consumable</option>
          </select>
          {errors.productType && <span className="err">{errors.productType}</span>}
        </div>

        <div className="field">
          <label htmlFor="client">Last Supplied To:</label>
          <select id="client"
            value={formData.lastSuppliedTo}
            onChange={(e) => setFormData({ ...formData, lastSuppliedTo: e.target.value })}>
            <option value="">Select a client</option>
            <option value="Client A">Client A</option>
            <option value="Client B">Client B</option>
            <option value="Client C">Client C</option>
            <option value="Client D">Client D</option>
          </select>
          {errors.lastSuppliedTo && <span className="err">{errors.lastSuppliedTo}</span>}
        </div>

        <button className="btn-primary" type="submit">Add Product</button>
      </form>
    </section>
  );
}

export default AddProduct;
