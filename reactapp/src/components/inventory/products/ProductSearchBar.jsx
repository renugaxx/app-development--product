// src/components/products/ProductSearchBar.jsx
import React, { useState } from 'react';

export default function ProductSearchBar({ onResults }) {
  const [q,setQ]=useState(''),[categoryId,setCategoryId]=useState(''),[supplierId,setSupplierId]=useState('');
  const [minPrice,setMin]=useState(''),[maxPrice,setMax]=useState('');
  const search = async ()=>{
    const params = new URLSearchParams();
    if(q) params.append('q', q);
    if(categoryId) params.append('categoryId', categoryId);
    if(supplierId) params.append('supplierId', supplierId);
    if(minPrice) params.append('minPrice', minPrice);
    if(maxPrice) params.append('maxPrice', maxPrice);
    const res = await fetch('http://localhost:8080/api/products/search?'+params.toString());
    onResults(await res.json());
  };
  return (
    <div className="card">
      <input placeholder="Search..." value={q} onChange={e=>setQ(e.target.value)} />
      <input placeholder="Min" value={minPrice} onChange={e=>setMin(e.target.value)} />
      <input placeholder="Max" value={maxPrice} onChange={e=>setMax(e.target.value)} />
      {/* Replace with real selects */}
      <input placeholder="CategoryId" value={categoryId} onChange={e=>setCategoryId(e.target.value)} />
      <input placeholder="SupplierId" value={supplierId} onChange={e=>setSupplierId(e.target.value)} />
      <button onClick={search}>Filter</button>
    </div>
  );
}
