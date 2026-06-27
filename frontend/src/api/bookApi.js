import api from './axiosConfig';

export const searchBooks = (params = {}) => api.get('/books', { params });
export const getFeaturedBooks = () => api.get('/books/featured');
export const getNewestBooks = () => api.get('/books/newest');
export const getBook = (bookId) => api.get(`/books/${bookId}`);
export const getCategories = () => api.get('/categories');
export const getBookReviews = (bookId) => api.get(`/reviews/books/${bookId}`);
export const submitReview = (payload) => api.post('/reviews', payload);
