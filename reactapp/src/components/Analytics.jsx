
// import React, { useEffect, useState } from "react";
// import {
//   LineChart,
//   Line,
//   XAxis,
//   YAxis,
//   CartesianGrid,
//   Tooltip,
//   ResponsiveContainer,
// } from "recharts";

// function Analytics() {
//   const [data, setData] = useState([]);
//   const [loading, setLoading] = useState(true); // track data loading

//   useEffect(() => {
//     (async () => {
//       try {
//         const res = await fetch("http://localhost:8080/inventoryHistory/all");
//         const raw = await res.json();

//         // Convert backend data into chart-friendly format
//         const formatted = raw.map((item) => ({
//           date: new Date(item.changedAt).toLocaleDateString("en-US", {
//             month: "short",
//             day: "numeric",
//           }),
//           stock: item.stockLevel,
//         }));

//         setData(formatted);
//       } catch (e) {
//         console.error("Error fetching chart data:", e);
//       } finally {
//         setLoading(false);
//       }
//     })();
//   }, []);

//   if (loading) {
//     return <div>Loading chart...</div>; // Prevent rendering chart until data is ready
//   }

//   if (!data.length) {
//     return <div>No data available</div>; // Handle empty data
//   }

//   return (
//     <div style={{ padding: "20px", textAlign: "center" }}>
//       <h2>📊 Sales / Inventory Analytics</h2>
//       <div style={{ width: "100%", height: 350 }}>
//         <ResponsiveContainer width="100%" height="100%">
//           <LineChart data={data}>
//             <CartesianGrid strokeDasharray="3 3" />
//             <XAxis dataKey="date" />
//             <YAxis />
//             <Tooltip />
//             <Line
//               type="monotone"
//               dataKey="stock"
//               stroke="#4CAF50"
//               strokeWidth={3}
//             />
//           </LineChart>
//         </ResponsiveContainer>
//       </div>
//     </div>
//   );
// }

// export default Analytics;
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
import "./Analytics.css"; // Import the CSS file

function Analytics() {
  const [data, setData] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    (async () => {
      try {
        const res = await fetch("http://localhost:8080/inventoryHistory/all");
        const raw = await res.json();

        const formatted = raw.map((item) => ({
          date: new Date(item.changedAt).toLocaleDateString("en-US", {
            month: "short",
            day: "numeric",
          }),
          stock: item.stockLevel,
        }));

        setData(formatted);
      } catch (e) {
        console.error("Error fetching chart data:", e);
      } finally {
        setLoading(false);
      }
    })();
  }, []);

  if (loading) {
    return <div className="analytics-loading">Loading chart...</div>;
  }

  if (!data.length) {
    return <div className="analytics-empty">No data available</div>;
  }

  return (
    <div className="analytics-container">
      <div className="analytics-card">
        <h2 className="analytics-title">📊 Sales / Inventory Analytics</h2>
        <div className="analytics-chart">
          <ResponsiveContainer width="100%" height="100%">
            <LineChart data={data}>
              <CartesianGrid strokeDasharray="3 3" stroke="#ddd" />
              <XAxis dataKey="date" stroke="#333" />
              <YAxis stroke="#333" />
              <Tooltip
                contentStyle={{
                  backgroundColor: "#fff",
                  borderRadius: "8px",
                  border: "1px solid #ddd",
                }}
              />
              <Line
                type="monotone"
                dataKey="stock"
                stroke="#4CAF50"
                strokeWidth={3}
                dot={{ r: 5, fill: "#4CAF50" }}
                activeDot={{ r: 8 }}
              />
            </LineChart>
          </ResponsiveContainer>
        </div>
      </div>
    </div>
  );
}

export default Analytics;
