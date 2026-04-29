import axios from 'axios';

const api = axios.create({
    baseURL: 'http://localhost:8080',
    headers: {
        'Content-Type': 'application/json',
    }
});

export const getStudents = (page = 0, size = 10) => api.get(`/students?page=${page}&size=${size}`);
export const getStudent = (id) => api.get(`/students/${id}`);
export const createStudent = (student) => api.post('/students', student);
export const updateStudent = (id, student) => api.put(`/students/${id}`, student);
export const deleteStudent = (id) => api.delete(`/students/${id}`);
export const searchStudents = (course) => api.get(`/students/search?course=${course}`);

export default api;
