import api from './axiosConfig';

export const getCart = () => api.get('/cart');
export const addToCart = (payload) => api.post('/cart', payload);
export const updateCart = (payload) => api.put('/cart', payload);
export const removeCartItem = (bookId) => api.delete(`/cart/${bookId}`);
export const clearCart = () => api.delete('/cart');
export const getWishlist = () => api.get('/wishlist');
export const addWishlist = (bookId) => api.post(`/wishlist/${bookId}`);
export const removeWishlist = (bookId) => api.delete(`/wishlist/${bookId}`);
