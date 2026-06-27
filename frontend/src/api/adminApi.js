import api from './axiosConfig';

export const getDashboard = () => api.get('/admin/dashboard');
export const getUsers = (params = {}) => api.get('/admin/users', { params });
export const setUserEnabled = (userId, enabled) => api.patch(`/admin/users/${userId}/enabled`, null, { params: { enabled } });
export const getAdminCategories = () => api.get('/admin/categories');
export const createCategory = (payload) => api.post('/admin/categories', payload);
export const updateCategory = (id, payload) => api.put(`/admin/categories/${id}`, payload);
export const deleteCategory = (id) => api.delete(`/admin/categories/${id}`);
export const createBook = (payload) => api.post('/admin/books', payload);
export const updateBook = (id, payload) => api.put(`/admin/books/${id}`, payload);
export const deleteBook = (id) => api.delete(`/admin/books/${id}`);
export const getAdminOrders = (params = {}) => api.get('/admin/orders', { params });
export const updateOrderStatus = (id, payload) => api.patch(`/admin/orders/${id}/status`, payload);
export const getAdminReviews = () => api.get('/admin/reviews');
export const approveReview = (id, approved) => api.patch(`/admin/reviews/${id}/approval`, null, { params: { approved } });
