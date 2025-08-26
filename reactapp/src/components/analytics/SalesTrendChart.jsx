import React, { useEffect, useState } from "react";
import {
  LineChart,
  Line,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip,
  ResponsiveContainer,
} from "recharts";

export default function SalesTrendChart() {
  const [data, setData] = useState([]);

  useEffect(() => {
    (async () => {
      try {
        const res = await fetch("http://localhost:8080/inventoryHistory/all");
        const raw = await res.json();
        console.log("Raw API Data:", raw);

        // Format data for chart
        const formatted = raw.map((item) => ({
          date: new Date(item.changedAt).toLocaleDateString("en-US", {
            month: "short",
            day: "numeric",
          }),
          stock: item.stockLevel,
        }));

        console.log("Formatted Chart Data:", formatted);
        setData(formatted);
      } catch (e) {
        console.error("Error fetching chart data:", e);
      }
    })();
  }, []);

  return (
    <div style={{ textAlign: "center", marginTop: "20px" }}>
      <h2>📊 Inventory Stock Trend</h2>
      <ResponsiveContainer width="90%" height={300}>
        <LineChart data={data}>
          <CartesianGrid strokeDasharray="3 3" />
          <XAxis dataKey="date" />
          <YAxis />
          <Tooltip />
          <Line
            type="monotone"
            dataKey="stock"
            stroke="#8884d8"
            strokeWidth={3}
          />
        </LineChart>
      </ResponsiveContainer>
    </div>
  );
}
