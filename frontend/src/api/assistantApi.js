import api from './axiosConfig';

export const recommendBooks = (preference) => api.post('/assistant/books', { preference });
