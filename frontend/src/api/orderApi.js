import api from './axiosConfig';

export const checkout = (payload) => api.post('/orders/checkout', payload);
export const getOrders = () => api.get('/orders');
export const getOrder = (orderNumber) => api.get(`/orders/${orderNumber}`);
export const downloadInvoice = (orderNumber) => api.get(`/orders/${orderNumber}/invoice`, { responseType: 'blob' });
