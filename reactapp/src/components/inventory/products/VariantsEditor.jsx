// src/components/products/VariantsEditor.jsx
import React, { useState } from 'react';
export default function VariantsEditor({ value=[], onChange }) {
  const [text, setText] = useState('');
  const add = () => { if(!text.trim()) return; onChange([...(value||[]), text.trim()]); setText(''); };
  return (
    <div>
      <div style={{display:'flex', gap:8}}>
        <input placeholder="e.g., Size:M" value={text} onChange={e=>setText(e.target.value)} />
        <button onClick={add}>Add</button>
      </div>
      <ul>{(value||[]).map((v,i)=><li key={i}>{v}</li>)}</ul>
    </div>
  );
}
