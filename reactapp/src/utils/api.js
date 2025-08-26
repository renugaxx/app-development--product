// src/api.js
import axios from "axios";

const API_BASE = "http://localhost:8080"; // Spring Boot backend

// ---------- USER ----------
export const addUser = (user) => axios.post(`${API_BASE}/users/add`, user);
export const getAllUsers = () => axios.get(`${API_BASE}/users/all`);
export const getUserById = (id) => axios.get(`${API_BASE}/users/${id}`);
export const updateUser = (id, user) => axios.put(`${API_BASE}/users/update/${id}`, user);
export const deleteUser = (id) => axios.delete(`${API_BASE}/users/delete/${id}`);
export const signupUser = (user) => axios.post(`${API_BASE}/users/add`, user);

// ---------- AUTH ----------
export const login = (credentials) => axios.post(`${API_BASE}/auth/login`, credentials);
export const signup = (user) => axios.post(`${API_BASE}/auth/signup`, user);
export const validateToken = (token, username) =>
  axios.get(`${API_BASE}/auth/validate`, { params: { token, username } });
export const getOtp = () => axios.get(`${API_BASE}/auth/otp`);
export const requestPasswordReset = (email) => axios.post(`${API_BASE}/auth/forgot`, { email });
export const resetPassword = (payload) => axios.post(`${API_BASE}/auth/reset`, payload);
export const loginUser = (credentials) => 
  axios.post(`${API_BASE}/auth/login`, credentials); // backend login endpoint
// ---------- PRODUCT ----------
export const addProduct = (product) => axios.post(`${API_BASE}/products/add`, product);
export const getAllProducts = () => axios.get(`${API_BASE}/products/all`);
export const getProductById = (id) => axios.get(`${API_BASE}/products/${id}`);
export const updateProduct = (id, product) => axios.put(`${API_BASE}/products/update/${id}`, product);
export const deleteProduct = (id) => axios.delete(`${API_BASE}/products/delete/${id}`);
export const searchProducts = (params) => axios.get(`${API_BASE}/products/search`, { params });
export const uploadProductImages = (id, files) => {
  const formData = new FormData();
  files.forEach(f => formData.append("files", f));
  return axios.post(`${API_BASE}/products/${id}/images`, formData, {
    headers: { "Content-Type": "multipart/form-data" },
  });
};
export const exportProductsCsv = () =>
  axios.get(`${API_BASE}/export/products.csv`, { responseType: "blob" });
export const generateProductQr = (id) => axios.post(`${API_BASE}/qrcode/product/${id}`);

// ---------- SUPPLIER ----------
export const addSupplier = (supplier) => axios.post(`${API_BASE}/supplier/add`, supplier);
export const getAllSuppliers = () => axios.get(`${API_BASE}/supplier/all`);
export const getSupplierById = (id) => axios.get(`${API_BASE}/supplier/${id}`);
export const updateSupplier = (id, supplier) => axios.put(`${API_BASE}/supplier/update/${id}`, supplier);
export const deleteSupplier = (id) => axios.delete(`${API_BASE}/supplier/delete/${id}`);

// ---------- INVENTORY ----------
export const addInventory = (inventory) => axios.post(`${API_BASE}/inventory/add`, inventory);
export const getAllInventories = () => axios.get(`${API_BASE}/inventory/all`);
export const getInventoryById = (id) => axios.get(`${API_BASE}/inventory/${id}`);
export const updateInventory = (id, inv) => axios.put(`${API_BASE}/inventory/update/${id}`, inv);
export const deleteInventory = (id) => axios.delete(`${API_BASE}/inventory/delete/${id}`);
export const getInventoryStats = () => axios.get(`${API_BASE}/inventory/dashboard`);

// ---------- INVENTORY HISTORY ----------
export const addInventoryHistory = (history) => axios.post(`${API_BASE}/inventoryHistory/add`, history);
export const getAllInventoryHistory = () => axios.get(`${API_BASE}/inventoryHistory/all`);
export const getInventoryHistoryById = (id) => axios.get(`${API_BASE}/inventoryHistory/${id}`);
export const updateInventoryHistory = (id, history) =>
  axios.put(`${API_BASE}/inventoryHistory/update/${id}`, history);
export const deleteInventoryHistory = (id) => axios.delete(`${API_BASE}/inventoryHistory/delete/${id}`);

// ---------- CATEGORIES ----------
export const addCategory = (category) => axios.post(`${API_BASE}/categories/add`, category);
export const getAllCategories = () => axios.get(`${API_BASE}/categories`);
export const getCategoryById = (id) => axios.get(`${API_BASE}/categories/${id}`);
export const updateCategory = (id, category) => axios.put(`${API_BASE}/categories/update/${id}`, category);
export const deleteCategory = (id) => axios.delete(`${API_BASE}/categories/delete/${id}`);

// ---------- NOTIFICATIONS ----------
export const getNotifications = () => axios.get(`${API_BASE}/notifications`);
export const markNotificationRead = (id) => axios.post(`${API_BASE}/notifications/${id}/read`);
export const getLowStockItems = () => axios.get(`${API_BASE}/lowStock`);
// ---------- PROFILE ----------
export const updateProfile = (id, profile) =>
  axios.put(`${API_BASE}/profile/${id}`, profile);

export const uploadAvatar = (id, file) => {
  const formData = new FormData();
  formData.append("file", file);
  return axios.post(`${API_BASE}/profile/${id}/avatar`, formData, {
    headers: { "Content-Type": "multipart/form-data" },
  });
};


// ---------- ANALYTICS ----------
export const getAllHistoryAnalytics = () => axios.get(`${API_BASE}/analytics/history`);
export const getHistoryByProduct = (productId) =>
  axios.get(`${API_BASE}/analytics/history/${productId}`);

export const generateQrForProduct = async (id) => {
  const response = await axios.post(`${API_BASE}/qrcode/product/${id}`, {}, {
    responseType: "arraybuffer", // important if backend returns byte[]
  });
  return response;
};