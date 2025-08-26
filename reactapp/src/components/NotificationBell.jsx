
import React, { useEffect, useState } from "react";

function NotificationBell() {
  const [lowStockItems, setLowStockItems] = useState([]);

  useEffect(() => {
    fetchLowStock();
  }, []);

  const fetchLowStock = async () => {
    try {
      const response = await fetch("http://localhost:8080/products/lowStock"); // ensure backend is running
      if (!response.ok) {
        console.error("Low stock endpoint not found:", response.status);
        setLowStockItems([]);
        return;
      }

      const data = await response.json();

      // Convert object to array if needed
      // For example, if backend returns { items: [...] }
      const itemsArray = Array.isArray(data) ? data : data.items || [];

      setLowStockItems(itemsArray);
    } catch (error) {
      console.error("Error fetching low stock:", error);
      setLowStockItems([]);
    }
  };

  return (
    <div>
      <button>
        🔔 Notifications ({lowStockItems.length})
      </button>
      {lowStockItems.length > 0 && (
        <ul>
          {lowStockItems.map((item, index) => (
            <li key={index}>{item.name || "Unnamed item"} - Low stock!</li>
          ))}
        </ul>
      )}
    </div>
  );
}

export default NotificationBell;
