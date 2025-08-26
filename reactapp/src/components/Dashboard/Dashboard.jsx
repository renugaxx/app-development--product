
import React, { useEffect, useState } from "react";
import { BarChart, Bar, XAxis, YAxis, Tooltip, Legend, CartesianGrid } from "recharts";

function Dashboard() {
  const [metrics, setMetrics] = useState({ total: 0, lowStock: 0, trends: "" });
  const [chartData, setChartData] = useState([]); // ✅ for charts

  useEffect(() => {
    fetch("http://localhost:8080/api/dashboard") // 🔗 adjust API endpoint
      .then((res) => res.json())
      .then((data) => {
        // ✅ handle object response
        setMetrics({
          total: data.totalProducts ?? 0,
          lowStock: data.lowStock ?? 0,
          trends: data.trends ?? "N/A",
        });

        // ✅ ensure chartData is always an array
        if (Array.isArray(data)) {
          setChartData(data);
        } else {
          setChartData([
            { name: "Total Products", value: data.totalProducts ?? 0 },
            { name: "Low Stock", value: data.lowStock ?? 0 },
          ]);
        }
      })
      .catch(() => {
        // ✅ fallback mock data
        setMetrics({ total: 120, lowStock: 8, trends: "Upward" });
        setChartData([
          { name: "Total Products", value: 120 },
          { name: "Low Stock", value: 8 },
        ]);
      });
  }, []);

  return (
    <div className="dashboard">
      <h2>Analytics Dashboard</h2>

      {/* ✅ Text metrics */}
      <p>Total Products: {metrics.total}</p>
      <p>Low Stock Alerts: {metrics.lowStock}</p>
      <p>Trends: {metrics.trends}</p>

      {/* ✅ Chart */}
      <BarChart width={500} height={300} data={chartData}>
        <CartesianGrid strokeDasharray="3 3" />
        <XAxis dataKey="name" />
        <YAxis />
        <Tooltip />
        <Legend />
        <Bar dataKey="value" fill="#8884d8" />
      </BarChart>
    </div>
  );
}

export default Dashboard;
