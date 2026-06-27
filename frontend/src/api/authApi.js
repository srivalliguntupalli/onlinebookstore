import api from './axiosConfig';

export const login = (payload) => api.post('/auth/login', payload);
export const register = (payload) => api.post('/auth/register', payload);
export const forgotPassword = (payload) => api.post('/auth/forgot-password', payload);
export const getProfile = () => api.get('/users/me');
export const updateProfile = (payload) => api.put('/users/me', payload);
export const changePassword = (payload) => api.patch('/users/me/password', payload);
