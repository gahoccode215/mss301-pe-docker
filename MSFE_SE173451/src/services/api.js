import axios from 'axios';

// Sử dụng relative path - nginx sẽ proxy đến api-gateway
const api = axios.create({
    baseURL: '/api',
    headers: {
        'Content-Type': 'application/json',
    },
});

api.interceptors.request.use((config) => {
    const token = localStorage.getItem('token');
    if (token) {
        config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
});

api.interceptors.response.use(
    response => response,
    error => {
        if (error.response) {
            console.error('API Error Details:', {
                status: error.response.status,
                data: error.response.data,
                headers: error.response.headers
            });
        }
        return Promise.reject(error);
    }
);

export const login = (email, password) =>
    api.post('/auth/login', { email, password });

export const getAllBlindBoxes = () =>
    api.get('/blindboxes');

export const createBlindBox = (data) =>
    api.post('/blindboxes', data);

export const updateBlindBox = (id, data) =>
    api.put(`/blindboxes/${id}`, data);

export const deleteBlindBox = (id) =>
    api.delete(`/blindboxes/${id}`);
