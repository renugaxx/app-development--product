// src/components/products/ProductImagesUploader.jsx
import React, { useState } from 'react';
export default function ProductImagesUploader({ productId }) {
  const [files, setFiles] = useState([]);
  const upload = async ()=>{
    const fd = new FormData();
    for(const f of files) fd.append('files', f);
    await fetch(`http://localhost:8080/api/products/${productId}/images`, { method:'POST', body: fd });
    alert('Uploaded');
  };
  return (
    <div>
      <input multiple type="file" onChange={e=>setFiles([...e.target.files])}/>
      <button onClick={upload}>Upload Images</button>
    </div>
  );
}
