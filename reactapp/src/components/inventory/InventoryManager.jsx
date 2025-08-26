// // import React, { useState } from "react";

// // function InventoryManager() {
// //   const [productId, setProductId] = useState("");
// //   const [adjustment, setAdjustment] = useState(0);

// //   const handleUpdate = () => {
// //     console.log(`Update stock for ${productId} by ${adjustment}`);
// //   };

// //   return (
// //     <div className="inventory-container">
// //       <h2>Inventory Tracking</h2>
// //       <input placeholder="Product ID" value={productId} onChange={(e) => setProductId(e.target.value)} />
// //       <input type="number" placeholder="Adjustment" value={adjustment} onChange={(e) => setAdjustment(Number(e.target.value))} />
// //       <button onClick={handleUpdate}>Update</button>
// //     </div>
// //   );
// // }
// // export default InventoryManager;
// import React, { useState } from "react";
// import "./InventoryManager.css"; // import the CSS

// function InventoryManager() {
//   const [productId, setProductId] = useState("");
//   const [adjustment, setAdjustment] = useState(0);
//   const [updates, setUpdates] = useState([]);

//   const handleUpdate = () => {
//     const newUpdate = {
//       id: Date.now(),
//       productId,
//       adjustment,
//     };
//     setUpdates([newUpdate, ...updates]);
//     setProductId("");
//     setAdjustment(0);
//   };

//   return (
//     <div className="inventory-wrapper">
//       <div className="inventory-container">
//         <h2>📦 Inventory Tracking</h2>
//         <input
//           className="inv-input"
//           placeholder="Product ID"
//           value={productId}
//           onChange={(e) => setProductId(e.target.value)}
//         />
//         <input
//           className="inv-input"
//           type="number"
//           placeholder="Adjustment"
//           value={adjustment}
//           onChange={(e) => setAdjustment(Number(e.target.value))}
//         />
//         <button className="inv-btn" onClick={handleUpdate}>
//           Update Stock
//         </button>
//       </div>

//       {/* Updates List */}
//       <div className="updates-list">
//         <h3>Recent Updates</h3>
//         {updates.length === 0 ? (
//           <p>No updates yet.</p>
//         ) : (
//           <ul>
//             {updates.map((update) => (
//               <li key={update.id}>
//                 Product <strong>{update.productId}</strong> adjusted by <strong>{update.adjustment}</strong>
//               </li>
//             ))}
//           </ul>
//         )}
//       </div>
//     </div>
//   );
// }

// export default InventoryManager;
import React, { useState } from "react";
import "./InventoryManager.css"; // import the CSS

function InventoryManager() {
  const [productId, setProductId] = useState("");
  const [adjustment, setAdjustment] = useState(0);
  const [updates, setUpdates] = useState([]);

  const handleUpdate = () => {
    if (!productId || adjustment === 0) return;
    const newUpdate = `Product ${productId} adjusted by ${adjustment}`;
    setUpdates([newUpdate, ...updates]);
    setProductId("");
    setAdjustment(0);
  };

  return (
    <div className="inventory-wrapper">
      <div className="inventory-container">
        <h2>📦 Inventory Tracking</h2>
        <input
          className="inv-input"
          placeholder="Product ID"
          value={productId}
          onChange={(e) => setProductId(e.target.value)}
        />
        <input
          className="inv-input"
          type="number"
          placeholder="Adjustment"
          value={adjustment}
          onChange={(e) => setAdjustment(Number(e.target.value))}
        />
        <button className="inv-btn" onClick={handleUpdate}>
          Update Stock
        </button>

        {/* Recent Updates section below */}
        {updates.length > 0 && (
          <div className="updates-box">
            <h3>Recent Updates</h3>
            <ul>
              {updates.map((update, index) => (
                <li key={index}>{update}</li>
              ))}
            </ul>
          </div>
        )}
      </div>
    </div>
  );
}

export default InventoryManager;
