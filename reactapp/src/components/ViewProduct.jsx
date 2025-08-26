
import React, { useEffect, useState } from 'react';
import './Table.css';

function ViewProduct() {
  const [products, setProducts] = useState([]);

  useEffect(() => {
    fetch('http://localhost:8080/products/all')
      .then((r) => (r.ok ? r.json() : []))
      .then(setProducts)
      .catch(() => setProducts([]));
  }, []);

  return (
    <section className="table-wrap">
      <h2 className="page-title">Product List</h2>
      
      {products.length === 0 ? (
        <p className="empty">No products found.</p>
      ) : (
        <div className="table-card glass">
          <table className="nice-table">
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Category</th>
                <th>Supplier Phone</th>
                <th>Manufacture Date</th>
                <th>Type</th>
                <th>Last Supplied To</th>
              </tr>
            </thead>
            <tbody>
              {products.map((p) => (
                <tr key={p.productId}>
                  <td>{p.productId}</td>
                  <td>{p.productName}</td>
                  <td>{p.productCategory}</td>
                  <td>{p.supplierPhone}</td>
                  <td>{p.manufactureDate}</td>
                  <td>{p.productType}</td>
                  <td>{p.lastSuppliedTo}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </section>
  );
}

export default ViewProduct;
