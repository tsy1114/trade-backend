import axios from 'axios';
import { ElMessage } from 'element-plus';

const request = axios.create({
    baseURL: 'http://localhost:8080/api',
    timeout: 10000
});

// 请求拦截器：自动添加Token
request.interceptors.request.use(
    config => {
        const token = localStorage.getItem('token');
        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }
        return config;
    },
    error => Promise.reject(error)
);

// 响应拦截器：统一处理错误
request.interceptors.response.use(
    response => response.data,
    error => {
        if (error.response?.status === 401) {
            ElMessage.error('请先登录');
            localStorage.removeItem('token');
            window.location.href = '/login';
        } else {
            ElMessage.error(error.response?.data?.message || '请求失败');
        }
        return Promise.reject(error);
    }
);

export default request;